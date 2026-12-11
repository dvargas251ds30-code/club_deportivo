
package com.campeonato.clubapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EquiposActivity extends AppCompatActivity {

    private EditText edtNombreEquipo;
    private EditText edtNombreDelegado;
    private EditText edtTelefonoEquipo;
    private EditText edtCorreoEquipo;
    private EditText edtCategoriaEquipo;
    private EditText edtCiudadEquipo;

    private EquipoDao equipoDao;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipos);

        ClubAppDatabase database =
                ClubAppDatabase.getDatabase(getApplicationContext());

        equipoDao = database.equipoDao();

        edtNombreEquipo = findViewById(R.id.edtNombreEquipo);
        edtNombreDelegado = findViewById(R.id.edtNombreDelegado);
        edtTelefonoEquipo = findViewById(R.id.edtTelefonoEquipo);
        edtCorreoEquipo = findViewById(R.id.edtCorreoEquipo);
        edtCategoriaEquipo = findViewById(R.id.edtCategoriaEquipo);
        edtCiudadEquipo = findViewById(R.id.edtCiudadEquipo);

        Button btnGuardarEquipo =
                findViewById(R.id.btnGuardarEquipo);

        Button btnVolverEquipos =
                findViewById(R.id.btnVolverEquipos);

        Button btnVerEquipos = findViewById(R.id.btnVerEquipos);

        btnVerEquipos.setOnClickListener(v -> {
            Intent intent = new Intent(EquiposActivity.this, ListaEquiposActivity.class);
            startActivity(intent);
        });

        btnGuardarEquipo.setOnClickListener(v -> registrarEquipo());

        btnVolverEquipos.setOnClickListener(v -> finish());
    }

    private void registrarEquipo() {

        String nombre = edtNombreEquipo.getText().toString().trim();
        String delegado = edtNombreDelegado.getText().toString().trim();
        String telefono = edtTelefonoEquipo.getText().toString().trim();
        String correo = edtCorreoEquipo.getText().toString().trim().toLowerCase();
        String categoria = edtCategoriaEquipo.getText().toString().trim();
        String ciudad = edtCiudadEquipo.getText().toString().trim();

        if (TextUtils.isEmpty(nombre)) {
            edtNombreEquipo.setError("Ingresa el nombre del equipo");
            edtNombreEquipo.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(delegado)) {
            edtNombreDelegado.setError("Ingresa el nombre del delegado");
            edtNombreDelegado.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(telefono)) {
            edtTelefonoEquipo.setError("Ingresa el teléfono");
            edtTelefonoEquipo.requestFocus();
            return;
        }

        if (!TextUtils.isEmpty(correo) &&
                !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreoEquipo.setError("Correo inválido");
            edtCorreoEquipo.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(categoria)) {
            edtCategoriaEquipo.setError("Ingresa la categoría");
            edtCategoriaEquipo.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(ciudad)) {
            edtCiudadEquipo.setError("Ingresa la ciudad");
            edtCiudadEquipo.requestFocus();
            return;
        }

        findViewById(R.id.btnGuardarEquipo).setEnabled(false);

        executor.execute(() -> {

            try {
                Equipo equipo = new Equipo(
                        nombre,
                        delegado,
                        telefono,
                        correo,
                        categoria,
                        ciudad
                );

                equipoDao.insertarEquipo(equipo);

                runOnUiThread(() -> {
                    Toast.makeText(
                            this,
                            "Equipo registrado correctamente",
                            Toast.LENGTH_LONG
                    ).show();

                    limpiarFormulario();
                    findViewById(R.id.btnGuardarEquipo).setEnabled(true);
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    findViewById(R.id.btnGuardarEquipo).setEnabled(true);

                    Toast.makeText(
                            this,
                            "No se pudo registrar el equipo",
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        });
    }

    private void limpiarFormulario() {
        edtNombreEquipo.setText("");
        edtNombreDelegado.setText("");
        edtTelefonoEquipo.setText("");
        edtCorreoEquipo.setText("");
        edtCategoriaEquipo.setText("");
        edtCiudadEquipo.setText("");
        edtNombreEquipo.requestFocus();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
