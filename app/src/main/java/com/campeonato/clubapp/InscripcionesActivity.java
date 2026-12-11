
package com.campeonato.clubapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class InscripcionesActivity extends AppCompatActivity {

    private Spinner spinnerEquiposInscripcion;
    private Spinner spinnerCampeonatosInscripcion;

    private List<Equipo> listaEquipos = new ArrayList<>();
    private List<Campeonato> listaCampeonatos = new ArrayList<>();

    private EquipoDao equipoDao;
    private CampeonatoDao campeonatoDao;
    private InscripcionDao inscripcionDao;

    private ExecutorService executor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inscripciones);

        Button btnVerInscripciones =
                findViewById(R.id.btnVerInscripciones);

        btnVerInscripciones.setOnClickListener(v -> {
            Intent intent = new Intent(
                    InscripcionesActivity.this,
                    ListaInscripcionesActivity.class
            );
            startActivity(intent);
        });

        spinnerEquiposInscripcion =
                findViewById(R.id.spinnerEquiposInscripcion);

        spinnerCampeonatosInscripcion =
                findViewById(R.id.spinnerCampeonatosInscripcion);

        Button btnGuardarInscripcion =
                findViewById(R.id.btnGuardarInscripcion);

        Button btnVolverInscripciones =
                findViewById(R.id.btnVolverInscripciones);

        executor = Executors.newSingleThreadExecutor();

        ClubAppDatabase db =
                ClubAppDatabase.getDatabase(getApplicationContext());

        equipoDao = db.equipoDao();
        campeonatoDao = db.campeonatoDao();
        inscripcionDao = db.inscripcionDao();

        cargarDatos();

        btnGuardarInscripcion.setOnClickListener(v -> guardarInscripcion());

        btnVolverInscripciones.setOnClickListener(v -> finish());
    }

    private void cargarDatos() {
        executor.execute(() -> {
            listaEquipos = equipoDao.obtenerEquiposActivos();
            listaCampeonatos = campeonatoDao.obtenerCampeonatosActivos();

            runOnUiThread(() -> {

                List<String> nombresEquipos = new ArrayList<>();

                for (Equipo equipo : listaEquipos) {
                    nombresEquipos.add(equipo.getNombreEquipo());
                }

                ArrayAdapter<String> adapterEquipos =
                        new ArrayAdapter<>(
                                this,
                                android.R.layout.simple_spinner_item,
                                nombresEquipos
                        );

                adapterEquipos.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item
                );

                spinnerEquiposInscripcion.setAdapter(adapterEquipos);

                List<String> nombresCampeonatos = new ArrayList<>();

                for (Campeonato campeonato : listaCampeonatos) {
                    nombresCampeonatos.add(
                            campeonato.getNombreCampeonato()
                    );
                }

                ArrayAdapter<String> adapterCampeonatos =
                        new ArrayAdapter<>(
                                this,
                                android.R.layout.simple_spinner_item,
                                nombresCampeonatos
                        );

                adapterCampeonatos.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item
                );

                spinnerCampeonatosInscripcion.setAdapter(
                        adapterCampeonatos
                );

                if (listaEquipos.isEmpty() || listaCampeonatos.isEmpty()) {
                    Toast.makeText(
                            this,
                            "Debes registrar equipos y campeonatos primero",
                            Toast.LENGTH_LONG
                    ).show();
                }
            });
        });
    }

    private void guardarInscripcion() {

        if (listaEquipos.isEmpty() || listaCampeonatos.isEmpty()) {
            Toast.makeText(
                    this,
                    "No hay equipos o campeonatos disponibles",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        Equipo equipoSeleccionado =
                listaEquipos.get(
                        spinnerEquiposInscripcion.getSelectedItemPosition()
                );

        Campeonato campeonatoSeleccionado =
                listaCampeonatos.get(
                        spinnerCampeonatosInscripcion.getSelectedItemPosition()
                );

        String fecha = new SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss",
                Locale.getDefault()
        ).format(new Date());

        Inscripcion inscripcion = new Inscripcion(
                equipoSeleccionado.getIdEquipo(),
                campeonatoSeleccionado.getIdCampeonato(),
                fecha,
                "Inscrito"
        );

        executor.execute(() -> {
            try {
                inscripcionDao.insertarInscripcion(inscripcion);

                runOnUiThread(() -> {
                    Toast.makeText(
                            this,
                            "Inscripción guardada correctamente",
                            Toast.LENGTH_LONG
                    ).show();
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    Toast.makeText(
                            this,
                            "Este equipo ya está inscrito o ocurrió un error",
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (executor != null) {
            executor.shutdown();
        }
    }
}
