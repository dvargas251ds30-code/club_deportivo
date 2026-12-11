package com.campeonato.clubapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ListaEquiposActivity extends AppCompatActivity {

    private ListView listViewEquipos;
    private EquipoAdapter adapter;
    private EquipoDao equipoDao;

    private final List<Equipo> listaEquipos = new ArrayList<>();

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_equipos);

        ClubAppDatabase database =
                ClubAppDatabase.getDatabase(getApplicationContext());

        equipoDao = database.equipoDao();

        listViewEquipos = findViewById(R.id.listViewEquipos);

        Button btnVolver = findViewById(R.id.btnVolverListaEquipos);

        adapter = new EquipoAdapter(this, listaEquipos);
        listViewEquipos.setAdapter(adapter);

        btnVolver.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarEquipos();
    }

    private void cargarEquipos() {
        executor.execute(() -> {
            List<Equipo> equipos = equipoDao.obtenerTodos();

            runOnUiThread(() -> {
                if (isFinishing() || isDestroyed()) {
                    return;
                }

                listaEquipos.clear();
                listaEquipos.addAll(equipos);
                adapter.notifyDataSetChanged();

                if (equipos.isEmpty()) {
                    Toast.makeText(
                            this,
                            "Todavía no hay equipos registrados",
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