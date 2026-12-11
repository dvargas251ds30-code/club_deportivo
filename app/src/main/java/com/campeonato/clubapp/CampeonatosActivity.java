
package com.campeonato.clubapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CampeonatosActivity extends AppCompatActivity {

    private EditText edtNombreCampeonato;
    private EditText edtDeporte;
    private EditText edtCategoriaCampeonato;
    private EditText edtFechaInicio;
    private EditText edtFechaFin;
    private EditText edtLugar;

    private CampeonatoDao campeonatoDao;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_campeonatos);

        ClubAppDatabase database =
                ClubAppDatabase.getDatabase(getApplicationContext());

        campeonatoDao = database.campeonatoDao();

        edtNombreCampeonato = findViewById(R.id.edtNombreCampeonato);
        edtDeporte = findViewById(R.id.edtDeporte);
        edtCategoriaCampeonato = findViewById(R.id.edtCategoriaCampeonato);
        edtFechaInicio = findViewById(R.id.edtFechaInicio);
        edtFechaFin = findViewById(R.id.edtFechaFin);
        edtLugar = findViewById(R.id.edtLugar);

        Button btnGuardar = findViewById(R.id.btnGuardarCampeonato);
        Button btnVolver = findViewById(R.id.btnVolverCampeonatos);
        Button btnVerCampeonatos = findViewById(R.id.btnVerCampeonatos);

        Button btnEstadisticasCampeonato = findViewById(R.id.btnEstadisticasCampeonato);

        btnEstadisticasCampeonato.setOnClickListener(v -> {
            Intent intent = new Intent(
                    CampeonatosActivity.this,
                    ListaCampeonatosActivity.class
            );

            intent.putExtra("modoEstadisticas", true);
            startActivity(intent);
        });

        Button btnTablaPosiciones = findViewById(R.id.btnTablaPosiciones);

        btnTablaPosiciones.setOnClickListener(v -> {
            Intent intent = new Intent(
                    CampeonatosActivity.this,
                    ListaCampeonatosActivity.class
            );

            intent.putExtra("modoTabla", true);

            startActivity(intent);
        });

        btnVerCampeonatos.setOnClickListener(v -> {
            Intent intent = new Intent(
                    CampeonatosActivity.this,
                    ListaCampeonatosActivity.class
            );
            startActivity(intent);
        });

        btnGuardar.setOnClickListener(v -> registrarCampeonato());
        btnVolver.setOnClickListener(v -> finish());
    }

    private void registrarCampeonato() {

        String nombre = edtNombreCampeonato.getText().toString().trim();
        String deporte = edtDeporte.getText().toString().trim();
        String categoria = edtCategoriaCampeonato.getText().toString().trim();
        String fechaInicio = edtFechaInicio.getText().toString().trim();
        String fechaFin = edtFechaFin.getText().toString().trim();
        String lugar = edtLugar.getText().toString().trim();

        if (TextUtils.isEmpty(nombre)) {
            edtNombreCampeonato.setError("Ingresa el nombre del campeonato");
            edtNombreCampeonato.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(deporte)) {
            edtDeporte.setError("Ingresa el deporte");
            edtDeporte.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(categoria)) {
            edtCategoriaCampeonato.setError("Ingresa la categoría");
            edtCategoriaCampeonato.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(fechaInicio)) {
            edtFechaInicio.setError("Ingresa la fecha de inicio");
            edtFechaInicio.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(fechaFin)) {
            edtFechaFin.setError("Ingresa la fecha de finalización");
            edtFechaFin.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(lugar)) {
            edtLugar.setError("Ingresa el lugar");
            edtLugar.requestFocus();
            return;
        }

        Button btnGuardar = findViewById(R.id.btnGuardarCampeonato);
        btnGuardar.setEnabled(false);

        executor.execute(() -> {
            try {
                Campeonato campeonato = new Campeonato(
                        nombre, deporte, categoria,
                        fechaInicio, fechaFin, lugar
                );

                campeonatoDao.insertarCampeonato(campeonato);

                runOnUiThread(() -> {
                    Toast.makeText(
                            this,
                            "Campeonato registrado correctamente",
                            Toast.LENGTH_LONG
                    ).show();

                    limpiarFormulario();
                    btnGuardar.setEnabled(true);
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    btnGuardar.setEnabled(true);
                    Toast.makeText(
                            this,
                            "No se pudo registrar el campeonato",
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        });
    }

    private void limpiarFormulario() {
        edtNombreCampeonato.setText("");
        edtDeporte.setText("");
        edtCategoriaCampeonato.setText("");
        edtFechaInicio.setText("");
        edtFechaFin.setText("");
        edtLugar.setText("");

        edtNombreCampeonato.requestFocus();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
