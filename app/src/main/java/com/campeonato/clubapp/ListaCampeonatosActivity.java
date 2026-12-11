
package com.campeonato.clubapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ListaCampeonatosActivity extends AppCompatActivity {

    private ListView listViewCampeonatos;
    private CampeonatoAdapter adapter;
    private CampeonatoDao campeonatoDao;

    private final List<Campeonato> listaCampeonatos = new ArrayList<>();

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_campeonatos);

        ClubAppDatabase database =
                ClubAppDatabase.getDatabase(getApplicationContext());

        campeonatoDao = database.campeonatoDao();

        listViewCampeonatos = findViewById(R.id.listViewCampeonatos);

        Button btnVolver =
                findViewById(R.id.btnVolverListaCampeonatos);

        adapter = new CampeonatoAdapter(this, listaCampeonatos);
        listViewCampeonatos.setAdapter(adapter);



        boolean modoTabla = getIntent().getBooleanExtra("modoTabla", false);
        boolean modoEstadisticas = getIntent().getBooleanExtra("modoEstadisticas", false);

        if (modoTabla || modoEstadisticas) {

            listViewCampeonatos.setOnItemClickListener((parent, view, position, id) -> {

                Campeonato campeonato = listaCampeonatos.get(position);

                Intent intent;

                if (modoTabla) {
                    intent = new Intent(
                            ListaCampeonatosActivity.this,
                            TablaPosicionesActivity.class
                    );
                } else {
                    intent = new Intent(
                            ListaCampeonatosActivity.this,
                            EstadisticasCampeonatoActivity.class
                    );
                }

                intent.putExtra("idCampeonato", campeonato.getIdCampeonato());
                startActivity(intent);
            });
        }

        btnVolver.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarCampeonatos();
    }

    private void cargarCampeonatos() {
        executor.execute(() -> {

            List<Campeonato> campeonatos =
                    campeonatoDao.obtenerTodos();

            runOnUiThread(() -> {

                if (isFinishing() || isDestroyed()) {
                    return;
                }

                listaCampeonatos.clear();
                listaCampeonatos.addAll(campeonatos);
                adapter.notifyDataSetChanged();

                if (campeonatos.isEmpty()) {
                    Toast.makeText(
                            this,
                            "Todavía no hay campeonatos registrados",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
