
package com.campeonato.clubapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EstadisticasCampeonatoActivity extends AppCompatActivity {

    private TextView txtTotalEquipos;
    private TextView txtTotalPartidos;
    private TextView txtPartidosFinalizados;
    private TextView txtPartidosPendientes;
    private TextView txtTotalGoles;
    private TextView txtEquipoMasGanador;

    private ExecutorService executorService;

    private int idCampeonato;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_estadisticas_campeonato);

        txtTotalEquipos = findViewById(R.id.txtTotalEquipos);
        txtTotalPartidos = findViewById(R.id.txtTotalPartidos);
        txtPartidosFinalizados = findViewById(R.id.txtPartidosFinalizados);
        txtPartidosPendientes = findViewById(R.id.txtPartidosPendientes);
        txtTotalGoles = findViewById(R.id.txtTotalGoles);
        txtEquipoMasGanador = findViewById(R.id.txtEquipoMasGanador);

        Button btnVolver = findViewById(R.id.btnVolverEstadisticas);

        executorService = Executors.newSingleThreadExecutor();

        idCampeonato = getIntent().getIntExtra("idCampeonato", -1);

        btnVolver.setOnClickListener(v -> finish());

        if (idCampeonato == -1) {
            Toast.makeText(this, "Campeonato no válido",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        cargarEstadisticas();
    }

    private void cargarEstadisticas() {

        executorService.execute(() -> {

            ClubAppDatabase db =
                    ClubAppDatabase.getDatabase(getApplicationContext());

            List<Inscripcion> inscripciones =
                    db.inscripcionDao().obtenerPorCampeonato(idCampeonato);

            List<Partido> partidos =
                    db.partidoDao().obtenerPorCampeonato(idCampeonato);

            int totalEquipos = inscripciones.size();
            int totalPartidos = partidos.size();
            int finalizados = 0;
            int pendientes = 0;
            int totalGoles = 0;

            Map<Integer, Integer> victorias = new HashMap<>();

            for (Inscripcion inscripcion : inscripciones) {
                victorias.put(inscripcion.getIdEquipo(), 0);
            }

            for (Partido partido : partidos) {

                if ("Finalizado".equalsIgnoreCase(partido.getEstado())) {

                    finalizados++;

                    totalGoles += partido.getGolesLocal();
                    totalGoles += partido.getGolesVisitante();

                    if (partido.getGolesLocal() > partido.getGolesVisitante()) {

                        int idLocal = partido.getIdEquipoLocal();

                        victorias.put(
                                idLocal,
                                victorias.getOrDefault(idLocal, 0) + 1
                        );

                    } else if (partido.getGolesVisitante()
                            > partido.getGolesLocal()) {

                        int idVisitante = partido.getIdEquipoVisitante();

                        victorias.put(
                                idVisitante,
                                victorias.getOrDefault(idVisitante, 0) + 1
                        );
                    }

                } else {
                    pendientes++;
                }
            }

            int maxVictorias = 0;
            String nombreGanador = "Sin victorias";

            for (Map.Entry<Integer, Integer> entrada : victorias.entrySet()) {

                if (entrada.getValue() > maxVictorias) {

                    maxVictorias = entrada.getValue();

                    Equipo equipo = db.equipoDao()
                            .buscarPorId(entrada.getKey());

                    if (equipo != null) {
                        nombreGanador = equipo.getNombreEquipo();
                    }
                }
            }

            final int equiposFinal = totalEquipos;
            final int partidosFinal = totalPartidos;
            final int finalizadosFinal = finalizados;
            final int pendientesFinal = pendientes;
            final int golesFinal = totalGoles;
            final String ganadorFinal = nombreGanador;

            runOnUiThread(() -> {

                txtTotalEquipos.setText(
                        "Total de equipos inscritos: " + equiposFinal);

                txtTotalPartidos.setText(
                        "Total de partidos: " + partidosFinal);

                txtPartidosFinalizados.setText(
                        "Partidos finalizados: " + finalizadosFinal);

                txtPartidosPendientes.setText(
                        "Partidos pendientes: " + pendientesFinal);

                txtTotalGoles.setText(
                        "Total de goles anotados: " + golesFinal);

                txtEquipoMasGanador.setText(
                        "Equipo con más victorias: " + ganadorFinal);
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

