
package com.campeonato.clubapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.content.Intent;
public class JugadoresActivity extends AppCompatActivity {

    private EditText edtNombresJugador;
    private EditText edtApellidosJugador;
    private EditText edtDocumentoJugador;
    private EditText edtNumeroCamiseta;
    private EditText edtPosicionJugador;

    private Spinner spinnerEquipos;

    private EquipoDao equipoDao;
    private JugadorDao jugadorDao;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    private final List<Equipo> listaEquipos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jugadores);

        Button btnVerJugadores = findViewById(R.id.btnVerJugadores);

        btnVerJugadores.setOnClickListener(v -> {
            Intent intent = new Intent(
                    JugadoresActivity.this,
                    ListaJugadoresActivity.class
            );
            startActivity(intent);
        });

        ClubAppDatabase database =
                ClubAppDatabase.getDatabase(getApplicationContext());

        equipoDao = database.equipoDao();
        jugadorDao = database.jugadorDao();

        edtNombresJugador = findViewById(R.id.edtNombresJugador);
        edtApellidosJugador = findViewById(R.id.edtApellidosJugador);
        edtDocumentoJugador = findViewById(R.id.edtDocumentoJugador);
        edtNumeroCamiseta = findViewById(R.id.edtNumeroCamiseta);
        edtPosicionJugador = findViewById(R.id.edtPosicionJugador);

        spinnerEquipos = findViewById(R.id.spinnerEquipos);

        Button btnGuardar = findViewById(R.id.btnGuardarJugador);
        Button btnVolver = findViewById(R.id.btnVolverJugadores);

        btnGuardar.setOnClickListener(v -> registrarJugador());
        btnVolver.setOnClickListener(v -> finish());

        cargarEquipos();
    }

    private void cargarEquipos() {

        executor.execute(() -> {
            List<Equipo> equipos = equipoDao.obtenerEquiposActivos();

            runOnUiThread(() -> {
                listaEquipos.clear();
                listaEquipos.addAll(equipos);

                List<String> nombresEquipos = new ArrayList<>();

                for (Equipo equipo : equipos) {
                    nombresEquipos.add(equipo.getNombreEquipo());
                }

                ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        nombresEquipos
                );

                adapter.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item
                );

                spinnerEquipos.setAdapter(adapter);

                if (equipos.isEmpty()) {
                    Toast.makeText(
                            this,
                            "Primero debes registrar un equipo",
                            Toast.LENGTH_LONG
                    ).show();
                }
            });
        });
    }

    private void registrarJugador() {

        String nombres = edtNombresJugador.getText().toString().trim();
        String apellidos = edtApellidosJugador.getText().toString().trim();
        String documento = edtDocumentoJugador.getText().toString().trim();
        String numeroTexto = edtNumeroCamiseta.getText().toString().trim();
        String posicion = edtPosicionJugador.getText().toString().trim();

        if (TextUtils.isEmpty(nombres)) {
            edtNombresJugador.setError("Ingresa los nombres");
            edtNombresJugador.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(apellidos)) {
            edtApellidosJugador.setError("Ingresa los apellidos");
            edtApellidosJugador.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(documento)) {
            edtDocumentoJugador.setError("Ingresa el documento");
            edtDocumentoJugador.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(numeroTexto)) {
            edtNumeroCamiseta.setError("Ingresa el número de camiseta");
            edtNumeroCamiseta.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(posicion)) {
            edtPosicionJugador.setError("Ingresa la posición");
            edtPosicionJugador.requestFocus();
            return;
        }

        if (listaEquipos.isEmpty()) {
            Toast.makeText(
                    this,
                    "Primero registra un equipo",
                    Toast.LENGTH_LONG
            ).show();
            return;
        }

        int numeroCamiseta;

        try {
            numeroCamiseta = Integer.parseInt(numeroTexto);

            if (numeroCamiseta < 0 || numeroCamiseta > 99) {
                edtNumeroCamiseta.setError("Ingresa un número entre 0 y 99");
                edtNumeroCamiseta.requestFocus();
                return;
            }

        } catch (NumberFormatException e) {
            edtNumeroCamiseta.setError("Número inválido");
            edtNumeroCamiseta.requestFocus();
            return;
        }

        int posicionEquipo = spinnerEquipos.getSelectedItemPosition();

        if (posicionEquipo < 0 || posicionEquipo >= listaEquipos.size()) {
            Toast.makeText(this, "Selecciona un equipo", Toast.LENGTH_SHORT).show();
            return;
        }

        Equipo equipoSeleccionado = listaEquipos.get(posicionEquipo);

        Button btnGuardar = findViewById(R.id.btnGuardarJugador);
        btnGuardar.setEnabled(false);

        executor.execute(() -> {
            try {
                Jugador jugador = new Jugador(
                        nombres,
                        apellidos,
                        documento,
                        numeroCamiseta,
                        posicion,
                        equipoSeleccionado.getIdEquipo()
                );

                jugadorDao.insertarJugador(jugador);

                runOnUiThread(() -> {
                    Toast.makeText(
                            this,
                            "Jugador registrado correctamente",
                            Toast.LENGTH_LONG
                    ).show();

                    limpiarFormulario();
                    btnGuardar.setEnabled(true);
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    btnGuardar.setEnabled(true);
                    Toast.makeText(
                            this,
                            "No se pudo registrar el jugador",
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        });
    }

    private void limpiarFormulario() {
        edtNombresJugador.setText("");
        edtApellidosJugador.setText("");
        edtDocumentoJugador.setText("");
        edtNumeroCamiseta.setText("");
        edtPosicionJugador.setText("");

        edtNombresJugador.requestFocus();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
