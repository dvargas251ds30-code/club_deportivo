
package com.campeonato.clubapp;

import android.database.sqlite.SQLiteConstraintException;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class UsuariosActivity extends AppCompatActivity {

    private EditText edtNombres;
    private EditText edtApellidos;
    private EditText edtCorreo;
    private EditText edtContrasena;
    private Spinner spnRol;

    private UsuarioDao usuarioDao;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_usuarios);

        // Conectar con la base de datos
        ClubAppDatabase database =
                ClubAppDatabase.getDatabase(getApplicationContext());

        usuarioDao = database.usuarioDao();

        // Conectar elementos XML
        edtNombres = findViewById(R.id.edtNombres);
        edtApellidos = findViewById(R.id.edtApellidos);
        edtCorreo = findViewById(R.id.edtCorreo);
        edtContrasena = findViewById(R.id.edtContrasena);

        spnRol = findViewById(R.id.spnRol);

        Button btnGuardar =
                findViewById(R.id.btnGuardarUsuario);

        Button btnVolver =
                findViewById(R.id.btnVolver);

        // Opciones de usuario
        String[] roles = {
                "DELEGADO",
                "ADMINISTRADOR"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        roles
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spnRol.setAdapter(adapter);

        // Registrar usuario
        btnGuardar.setOnClickListener(v -> registrarUsuario());

        // Regresar al menú
        btnVolver.setOnClickListener(v -> finish());
    }

    private void registrarUsuario() {

        String nombres = edtNombres.getText().toString().trim();
        String apellidos = edtApellidos.getText().toString().trim();
        String correo = edtCorreo.getText().toString().trim().toLowerCase();
        String contrasena = edtContrasena.getText().toString();

        String rol = spnRol.getSelectedItem().toString();

        // Validaciones
        if (TextUtils.isEmpty(nombres)) {
            edtNombres.setError("Ingresa los nombres");
            edtNombres.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(apellidos)) {
            edtApellidos.setError("Ingresa los apellidos");
            edtApellidos.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreo.setError("Correo electrónico inválido");
            edtCorreo.requestFocus();
            return;
        }

        if (contrasena.length() < 8) {
            edtContrasena.setError(
                    "La contraseña debe tener al menos 8 caracteres"
            );
            edtContrasena.requestFocus();
            return;
        }

        btnBloquearFormulario(true);

        // Guardar fuera del hilo principal
        executor.execute(() -> {

            try {

                // Comprobar correo duplicado
                int existe = usuarioDao.contarPorCorreo(correo);

                if (existe > 0) {
                    runOnUiThread(() -> {
                        btnBloquearFormulario(false);
                        edtCorreo.setError("Este correo ya está registrado");
                        edtCorreo.requestFocus();
                    });
                    return;
                }

                // Proteger la contraseña
                String hash = generarHash(contrasena);

                Usuario usuario = new Usuario(
                        nombres,
                        apellidos,
                        correo,
                        hash,
                        rol
                );

                usuarioDao.insertarUsuario(usuario);

                runOnUiThread(() -> {

                    Toast.makeText(
                            this,
                            "Usuario registrado correctamente",
                            Toast.LENGTH_LONG
                    ).show();

                    limpiarFormulario();
                    btnBloquearFormulario(false);
                });

            } catch (SQLiteConstraintException e) {

                runOnUiThread(() -> {
                    btnBloquearFormulario(false);
                    edtCorreo.setError("El correo ya está registrado");
                });

            } catch (Exception e) {

                runOnUiThread(() -> {
                    btnBloquearFormulario(false);

                    Toast.makeText(
                            this,
                            "No se pudo registrar el usuario",
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        });
    }

    // Hash de contraseña con sal aleatoria
    private String generarHash(String contrasena) throws Exception {

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        KeySpec spec = new PBEKeySpec(
                contrasena.toCharArray(),
                salt,
                120000,
                256
        );

        SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] hash = factory.generateSecret(spec).getEncoded();

        return convertirHex(salt) + ":" + convertirHex(hash);
    }

    private String convertirHex(byte[] datos) {

        StringBuilder resultado = new StringBuilder();

        for (byte b : datos) {
            resultado.append(String.format("%02x", b & 0xff));
        }

        return resultado.toString();
    }

    private void limpiarFormulario() {

        edtNombres.setText("");
        edtApellidos.setText("");
        edtCorreo.setText("");
        edtContrasena.setText("");

        spnRol.setSelection(0);
        edtNombres.requestFocus();
    }

    private void btnBloquearFormulario(boolean bloquear) {

        findViewById(R.id.btnGuardarUsuario)
                .setEnabled(!bloquear);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
