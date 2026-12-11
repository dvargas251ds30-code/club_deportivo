
package com.campeonato.clubapp;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PartidosActivity extends AppCompatActivity {

    private Spinner spinnerCampeonatosPartido;
    private Spinner spinnerEquipoLocal;
    private Spinner spinnerEquipoVisitante;

    private EditText edtFechaHoraPartido;
    private EditText edtLugarPartido;

    private List<Campeonato> listaCampeonatos = new ArrayList<>();
    private List<Equipo> listaEquipos = new ArrayList<>();

    private CampeonatoDao campeonatoDao;
    private EquipoDao equipoDao;
    private InscripcionDao inscripcionDao;
    private PartidoDao partidoDao;

    private ExecutorService executor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_partidos);

        spinnerCampeonatosPartido =
                findViewById(R.id.spinnerCampeonatosPartido);

        spinnerEquipoLocal =
                findViewById(R.id.spinnerEquipoLocal);

        spinnerEquipoVisitante =
                findViewById(R.id.spinnerEquipoVisitante);

        edtFechaHoraPartido =
                findViewById(R.id.edtFechaHoraPartido);

        edtLugarPartido =
                findViewById(R.id.edtLugarPartido);

        Button btnGuardarPartido =
                findViewById(R.id.btnGuardarPartido);

        Button btnVolverPartidos =
                findViewById(R.id.btnVolverPartidos);



        executor = Executors.newSingleThreadExecutor();

        ClubAppDatabase db =
                ClubAppDatabase.getDatabase(getApplicationContext());

        campeonatoDao = db.campeonatoDao();
        equipoDao = db.equipoDao();
        inscripcionDao = db.inscripcionDao();
        partidoDao = db.partidoDao();

        cargarCampeonatos();

        spinnerCampeonatosPartido.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        if (!listaCampeonatos.isEmpty()) {
                            cargarEquiposInscritos(
                                    listaCampeonatos.get(position)
                                            .getIdCampeonato()
                            );
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                }
        );

        btnGuardarPartido.setOnClickListener(v -> guardarPartido());

        btnVolverPartidos.setOnClickListener(v -> finish());

        Button btnVerPartidos = findViewById(R.id.btnVerPartidos);

        btnVerPartidos.setOnClickListener(v -> {
            Intent intent = new Intent(
                    PartidosActivity.this,
                    ListaPartidosActivity.class
            );
            startActivity(intent);
        });
    }

    private void cargarCampeonatos() {
        executor.execute(() -> {
            listaCampeonatos = campeonatoDao.obtenerCampeonatosActivos();

            runOnUiThread(() -> {

                List<String> nombres = new ArrayList<>();

                for (Campeonato campeonato : listaCampeonatos) {
                    nombres.add(campeonato.getNombreCampeonato());
                }

                ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        nombres
                );

                adapter.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item
                );

                spinnerCampeonatosPartido.setAdapter(adapter);

                if (listaCampeonatos.isEmpty()) {
                    Toast.makeText(
                            this,
                            "Primero debes registrar un campeonato",
                            Toast.LENGTH_LONG
                    ).show();
                }
            });
        });
    }

    private void cargarEquiposInscritos(int idCampeonato) {
        executor.execute(() -> {

            List<Inscripcion> inscripciones =
                    inscripcionDao.obtenerPorCampeonato(idCampeonato);

            List<Equipo> equipos = new ArrayList<>();

            for (Inscripcion inscripcion : inscripciones) {
                Equipo equipo = equipoDao.buscarPorId(
                        inscripcion.getIdEquipo()
                );

                if (equipo != null && equipo.isActivo()) {
                    equipos.add(equipo);
                }
            }

            listaEquipos = equipos;

            runOnUiThread(() -> {

                List<String> nombres = new ArrayList<>();

                for (Equipo equipo : listaEquipos) {
                    nombres.add(equipo.getNombreEquipo());
                }

                ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        nombres
                );

                adapter.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item
                );

                spinnerEquipoLocal.setAdapter(adapter);
                spinnerEquipoVisitante.setAdapter(adapter);

                if (listaEquipos.size() < 2) {
                    Toast.makeText(
                            this,
                            "Se necesitan al menos dos equipos inscritos",
                            Toast.LENGTH_LONG
                    ).show();
                }
            });
        });
    }

    private void guardarPartido() {

        if (listaCampeonatos.isEmpty() || listaEquipos.size() < 2) {
            Toast.makeText(
                    this,
                    "No hay suficientes equipos inscritos",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        String fechaHora = edtFechaHoraPartido.getText()
                .toString().trim();

        String lugar = edtLugarPartido.getText()
                .toString().trim();

        if (fechaHora.isEmpty() || lugar.isEmpty()) {
            Toast.makeText(
                    this,
                    "Completa la fecha, hora y lugar",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        int posicionLocal =
                spinnerEquipoLocal.getSelectedItemPosition();

        int posicionVisitante =
                spinnerEquipoVisitante.getSelectedItemPosition();

        if (posicionLocal == posicionVisitante) {
            Toast.makeText(
                    this,
                    "Selecciona dos equipos diferentes",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        Campeonato campeonato = listaCampeonatos.get(
                spinnerCampeonatosPartido.getSelectedItemPosition()
        );

        Equipo local = listaEquipos.get(posicionLocal);
        Equipo visitante = listaEquipos.get(posicionVisitante);

        Partido partido = new Partido(
                campeonato.getIdCampeonato(),
                local.getIdEquipo(),
                visitante.getIdEquipo(),
                fechaHora,
                lugar
        );

        executor.execute(() -> {
            try {
                partidoDao.insertarPartido(partido);

                runOnUiThread(() -> {
                    Toast.makeText(
                            this,
                            "Partido programado correctamente",
                            Toast.LENGTH_LONG
                    ).show();

                    edtFechaHoraPartido.setText("");
                    edtLugarPartido.setText("");
                });

            } catch (Exception e) {
                runOnUiThread(() ->
                        Toast.makeText(
                                this,
                                "No se pudo guardar el partido",
                                Toast.LENGTH_LONG
                        ).show()
                );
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

