
package com.campeonato.clubapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

import java.security.spec.KeySpec;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class LoginActivity extends AppCompatActivity {

    private EditText edtCorreoLogin;
    private EditText edtContrasenaLogin;

    private UsuarioDao usuarioDao;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        ClubAppDatabase database =
                ClubAppDatabase.getDatabase(getApplicationContext());

        usuarioDao = database.usuarioDao();

        edtCorreoLogin = findViewById(R.id.edtCorreoLogin);
        edtContrasenaLogin = findViewById(R.id.edtContrasenaLogin);

        Button btnIniciarSesion =
                findViewById(R.id.btnIniciarSesion);

        btnIniciarSesion.setOnClickListener(v -> iniciarSesion());
    }

    private void iniciarSesion() {

        String correo = edtCorreoLogin.getText()
                .toString().trim().toLowerCase();

        String contrasena = edtContrasenaLogin.getText()
                .toString();

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreoLogin.setError("Ingresa un correo válido");
            edtCorreoLogin.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(contrasena)) {
            edtContrasenaLogin.setError("Ingresa tu contraseña");
            edtContrasenaLogin.requestFocus();
            return;
        }

        findViewById(R.id.btnIniciarSesion).setEnabled(false);

        executor.execute(() -> {
            try {
                Usuario usuario =
                        usuarioDao.buscarUsuarioParaLogin(correo);

                boolean valido = usuario != null &&
                        verificarContrasena(
                                contrasena,
                                usuario.getContrasenaHash()
                        );

                runOnUiThread(() -> {
                    findViewById(R.id.btnIniciarSesion)
                            .setEnabled(true);

                    if (valido) {
                        Toast.makeText(
                                this,
                                "Bienvenido, " + usuario.getNombres(),
                                Toast.LENGTH_LONG
                        ).show();

                        Intent intent = new Intent(
                                LoginActivity.this,
                                MainActivity.class
                        );

                        startActivity(intent);
                        finish();

                    } else {
                        Toast.makeText(
                                this,
                                "Correo o contraseña incorrectos",
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    findViewById(R.id.btnIniciarSesion)
                            .setEnabled(true);

                    Toast.makeText(
                            this,
                            "Error al iniciar sesión",
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        });
    }

    private boolean verificarContrasena(
            String contrasena,
            String hashGuardado
    ) throws Exception {

        String[] partes = hashGuardado.split(":");

        if (partes.length != 2) {
            return false;
        }

        byte[] salt = convertirBytes(partes[0]);
        byte[] hashOriginal = convertirBytes(partes[1]);

        KeySpec spec = new PBEKeySpec(
                contrasena.toCharArray(),
                salt,
                120000,
                256
        );

        SecretKeyFactory factory =
                SecretKeyFactory.getInstance(
                        "PBKDF2WithHmacSHA256"
                );

        byte[] hashCalculado =
                factory.generateSecret(spec).getEncoded();

        if (hashCalculado.length != hashOriginal.length) {
            return false;
        }

        int diferencia = 0;

        for (int i = 0; i < hashCalculado.length; i++) {
            diferencia |= hashCalculado[i] ^ hashOriginal[i];
        }

        return diferencia == 0;
    }

    private byte[] convertirBytes(String hexadecimal) {

        if (hexadecimal.length() % 2 != 0) {
            throw new IllegalArgumentException("Hash inválido");
        }

        byte[] datos = new byte[hexadecimal.length() / 2];

        for (int i = 0; i < datos.length; i++) {
            int posicion = i * 2;

            datos[i] = (byte) Integer.parseInt(
                    hexadecimal.substring(posicion, posicion + 2),
                    16
            );
        }

        return datos;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
