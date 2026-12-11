
package com.campeonato.clubapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.content.Intent;
public class ListaPartidosActivity extends AppCompatActivity {

    private ListView listViewPartidos;
    private PartidoAdapter adapter;

    private final List<Partido> listaPartidos = new ArrayList<>();

    private final Map<Integer, String> nombresEquipos = new HashMap<>();
    private final Map<Integer, String> nombresCampeonatos = new HashMap<>();

    private ExecutorService executorService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_partidos);

        listViewPartidos = findViewById(R.id.listViewPartidos);

        Button btnVolver = findViewById(R.id.btnVolverListaPartidos);

        executorService = Executors.newSingleThreadExecutor();

        adapter = new PartidoAdapter(
                this,
                listaPartidos,
                nombresEquipos,
                nombresCampeonatos
        );

        listViewPartidos.setAdapter(adapter);


        listViewPartidos.setOnItemClickListener((parent, view, position, id) -> {

            Partido partido = listaPartidos.get(position);

            Intent intent = new Intent(
                    ListaPartidosActivity.this,
                    ResultadoPartidoActivity.class
            );

            intent.putExtra("idPartido", partido.getIdPartido());

            startActivity(intent);
        });


        btnVolver.setOnClickListener(v -> finish());

        cargarPartidos();
    }

    private void cargarPartidos() {

        executorService.execute(() -> {

            ClubAppDatabase db =
                    ClubAppDatabase.getDatabase(getApplicationContext());

            List<Partido> partidos = db.partidoDao().obtenerTodos();

            List<Equipo> equipos = db.equipoDao().obtenerTodos();

            List<Campeonato> campeonatos =
                    db.campeonatoDao().obtenerTodos();

            nombresEquipos.clear();

            for (Equipo equipo : equipos) {
                nombresEquipos.put(
                        equipo.getIdEquipo(),
                        equipo.getNombreEquipo()
                );
            }

            nombresCampeonatos.clear();

            for (Campeonato campeonato : campeonatos) {
                nombresCampeonatos.put(
                        campeonato.getIdCampeonato(),
                        campeonato.getNombreCampeonato()
                );
            }

            runOnUiThread(() -> {
                listaPartidos.clear();
                listaPartidos.addAll(partidos);
                adapter.notifyDataSetChanged();
            });
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (executorService != null) {
            cargarPartidos();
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

