
package com.campeonato.clubapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ResultadoPartidoActivity extends AppCompatActivity {

    private TextView txtPartidoResultado;
    private EditText edtGolesLocal;
    private EditText edtGolesVisitante;
    private Button btnGuardarResultado;

    private ExecutorService executorService;

    private int idPartido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado_partido);

        txtPartidoResultado = findViewById(R.id.txtPartidoResultado);
        edtGolesLocal = findViewById(R.id.edtGolesLocal);
        edtGolesVisitante = findViewById(R.id.edtGolesVisitante);
        btnGuardarResultado = findViewById(R.id.btnGuardarResultado);

        executorService = Executors.newSingleThreadExecutor();

        idPartido = getIntent().getIntExtra("idPartido", -1);

        if (idPartido == -1) {
            Toast.makeText(this, "Partido no válido", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        cargarPartido();

        btnGuardarResultado.setOnClickListener(v -> guardarResultado());
    }

    private void cargarPartido() {

        executorService.execute(() -> {

            Partido partido = ClubAppDatabase
                    .getDatabase(getApplicationContext())
                    .partidoDao()
                    .buscarPorId(idPartido);

            runOnUiThread(() -> {

                if (partido == null) {
                    Toast.makeText(this, "No se encontró el partido",
                            Toast.LENGTH_SHORT).show();
                    finish();
                    return;
                }

                txtPartidoResultado.setText(
                        "Equipo " + partido.getIdEquipoLocal()
                                + " vs Equipo " + partido.getIdEquipoVisitante()
                );

                edtGolesLocal.setText(String.valueOf(partido.getGolesLocal()));
                edtGolesVisitante.setText(String.valueOf(partido.getGolesVisitante()));
            });
        });
    }

    private void guardarResultado() {

        String golesLocalTexto = edtGolesLocal.getText().toString().trim();
        String golesVisitanteTexto = edtGolesVisitante.getText().toString().trim();

        if (golesLocalTexto.isEmpty() || golesVisitanteTexto.isEmpty()) {
            Toast.makeText(this, "Ingresa ambos resultados",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int golesLocal;
        int golesVisitante;

        try {
            golesLocal = Integer.parseInt(golesLocalTexto);
            golesVisitante = Integer.parseInt(golesVisitanteTexto);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingresa números válidos",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (golesLocal < 0 || golesVisitante < 0) {
            Toast.makeText(this, "Los goles no pueden ser negativos",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        final int local = golesLocal;
        final int visitante = golesVisitante;

        executorService.execute(() -> {

            int resultado = ClubAppDatabase
                    .getDatabase(getApplicationContext())
                    .partidoDao()
                    .actualizarResultado(idPartido, local, visitante);

            runOnUiThread(() -> {

                if (resultado > 0) {
                    Toast.makeText(this, "Resultado guardado correctamente",
                            Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "No se pudo guardar el resultado",
                            Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (executorService != null) {
            executorService.shutdown();
        }
    }
}

