
package com.campeonato.clubapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ListaJugadoresActivity extends AppCompatActivity {

    private ListView listViewJugadores;
    private JugadorAdapter adapter;
    private ExecutorService executor;

    private JugadorDao jugadorDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_jugadores);

        listViewJugadores = findViewById(R.id.listViewJugadores);
        Button btnVolver = findViewById(R.id.btnVolverListaJugadores);

        executor = Executors.newSingleThreadExecutor();

        ClubAppDatabase db = ClubAppDatabase.getDatabase(getApplicationContext());
        jugadorDao = db.jugadorDao();

        btnVolver.setOnClickListener(v -> finish());

        cargarJugadores();
    }

    private void cargarJugadores() {
        executor.execute(() -> {
            List<Jugador> jugadores = jugadorDao.obtenerTodos();

            runOnUiThread(() -> {
                adapter = new JugadorAdapter(
                        ListaJugadoresActivity.this,
                        jugadores
                );

                listViewJugadores.setAdapter(adapter);

                if (jugadores.isEmpty()) {
                    Toast.makeText(
                            ListaJugadoresActivity.this,
                            "Todavía no hay jugadores registrados",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (executor != null && jugadorDao != null) {
            cargarJugadores();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (executor != null) {
            executor.shutdown();
        }
    }
}
