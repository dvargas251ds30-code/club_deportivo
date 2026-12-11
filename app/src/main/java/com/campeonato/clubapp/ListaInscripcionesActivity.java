
package com.campeonato.clubapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ListaInscripcionesActivity extends AppCompatActivity {

    private ListView listViewInscripciones;
    private InscripcionAdapter adapter;
    private InscripcionDao inscripcionDao;
    private ExecutorService executor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_inscripciones);

        listViewInscripciones =
                findViewById(R.id.listViewInscripciones);

        Button btnVolver =
                findViewById(R.id.btnVolverListaInscripciones);

        executor = Executors.newSingleThreadExecutor();

        ClubAppDatabase db =
                ClubAppDatabase.getDatabase(getApplicationContext());

        inscripcionDao = db.inscripcionDao();

        btnVolver.setOnClickListener(v -> finish());

        cargarInscripciones();
    }

    private void cargarInscripciones() {
        executor.execute(() -> {

            List<Inscripcion> inscripciones =
                    inscripcionDao.obtenerTodas();

            runOnUiThread(() -> {

                adapter = new InscripcionAdapter(
                        ListaInscripcionesActivity.this,
                        inscripciones
                );

                listViewInscripciones.setAdapter(adapter);

                if (inscripciones.isEmpty()) {
                    Toast.makeText(
                            ListaInscripcionesActivity.this,
                            "Todavía no hay inscripciones registradas",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (executor != null && inscripcionDao != null) {
            cargarInscripciones();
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
