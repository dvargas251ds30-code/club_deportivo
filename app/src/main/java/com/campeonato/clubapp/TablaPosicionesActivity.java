
package com.campeonato.clubapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TablaPosicionesActivity extends AppCompatActivity {

    private ListView listViewPosiciones;
    private PosicionEquipoAdapter adapter;

    private final List<PosicionEquipo> listaPosiciones = new ArrayList<>();

    private ExecutorService executorService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tabla_posiciones);

        listViewPosiciones = findViewById(R.id.listViewPosiciones);

        Button btnVolver = findViewById(R.id.btnVolverTablaPosiciones);

        executorService = Executors.newSingleThreadExecutor();

        adapter = new PosicionEquipoAdapter(this, listaPosiciones);

        listViewPosiciones.setAdapter(adapter);

        btnVolver.setOnClickListener(v -> finish());

        cargarTablaPosiciones();
    }

    private void cargarTablaPosiciones() {

        int idCampeonato = getIntent().getIntExtra("idCampeonato", -1);

        if (idCampeonato == -1) {
            Toast.makeText(this, "No se seleccionó un campeonato",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        executorService.execute(() -> {

            ClubAppDatabase db =
                    ClubAppDatabase.getDatabase(getApplicationContext());

            List<Inscripcion> inscripciones =
                    db.inscripcionDao().obtenerPorCampeonato(idCampeonato);

            List<Partido> partidos =
                    db.partidoDao().obtenerPorCampeonato(idCampeonato);

            Map<Integer, PosicionEquipo> posiciones = new HashMap<>();

            for (Inscripcion inscripcion : inscripciones) {

                Equipo equipo = db.equipoDao()
                        .buscarPorId(inscripcion.getIdEquipo());

                if (equipo != null) {
                    posiciones.put(
                            equipo.getIdEquipo(),
                            new PosicionEquipo(
                                    equipo.getIdEquipo(),
                                    equipo.getNombreEquipo()
                            )
                    );
                }
            }

            for (Partido partido : partidos) {

                if (!"Finalizado".equalsIgnoreCase(partido.getEstado())) {
                    continue;
                }

                PosicionEquipo local =
                        posiciones.get(partido.getIdEquipoLocal());

                PosicionEquipo visitante =
                        posiciones.get(partido.getIdEquipoVisitante());

                if (local == null || visitante == null) {
                    continue;
                }

                local.registrarPartido(
                        partido.getGolesLocal(),
                        partido.getGolesVisitante()
                );

                visitante.registrarPartido(
                        partido.getGolesVisitante(),
                        partido.getGolesLocal()
                );
            }

            List<PosicionEquipo> resultado =
                    new ArrayList<>(posiciones.values());

            resultado.sort(
                    Comparator.comparingInt(PosicionEquipo::getPuntos)
                            .reversed()
                            .thenComparing(
                                    Comparator.comparingInt(
                                            PosicionEquipo::getDiferenciaGoles
                                    ).reversed()
                            )
                            .thenComparing(
                                    Comparator.comparingInt(
                                            PosicionEquipo::getGolesFavor
                                    ).reversed()
                            )
            );

            runOnUiThread(() -> {
                listaPosiciones.clear();
                listaPosiciones.addAll(resultado);
                adapter.notifyDataSetChanged();
            });
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (executorService != null) {
            cargarTablaPosiciones();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (executorService != null) {
            executorService.shutdown();
        }
    }
}
