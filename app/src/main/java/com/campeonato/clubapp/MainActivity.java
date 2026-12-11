
package com.campeonato.clubapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnEquipos, btnCampeonatos;
    Button btnJugadores, btnInscripciones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button btnListaEquipos = findViewById(R.id.btnListaEquipos);
        Button btnListaCampeonatos =
                findViewById(R.id.btnListaCampeonatos);
        btnEquipos = findViewById(R.id.btnEquipos);
        btnCampeonatos = findViewById(R.id.btnCampeonatos);
        btnJugadores = findViewById(R.id.btnJugadores);
        btnInscripciones = findViewById(R.id.btnInscripciones);







        btnEquipos.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EquiposActivity.class);
            startActivity(intent);
        });

        btnListaEquipos.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListaEquiposActivity.class);
            startActivity(intent);
        });
        btnListaCampeonatos.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    ListaCampeonatosActivity.class
            );
            startActivity(intent);
        });

        btnCampeonatos.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CampeonatosActivity.class);
            startActivity(intent);
        });

        btnJugadores.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, JugadoresActivity.class);
            startActivity(intent);
        });

        btnInscripciones.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    InscripcionesActivity.class
            );
            startActivity(intent);
        });

        Button btnPartidos = findViewById(R.id.btnPartidos);


        btnPartidos.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    PartidosActivity.class
            );
            startActivity(intent);
        });



        Button btnListaUsuarios = findViewById(R.id.btnListaUsuarios);

        btnListaUsuarios.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    ListaUsuariosActivity.class
            );
            startActivity(intent);
        });

        Button btnUsuarios = findViewById(R.id.btnUsuarios);

        btnUsuarios.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    UsuariosActivity.class
            );

            startActivity(intent);
        });

        Button btnListaJugadores = findViewById(R.id.btnListaJugadores);

        btnListaJugadores.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    ListaJugadoresActivity.class
            );
            startActivity(intent);
        });

        Button btnListaInscripciones =
                findViewById(R.id.btnListaInscripciones);

        btnListaInscripciones.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    ListaInscripcionesActivity.class
            );
            startActivity(intent);
        });


        Button btnListaPartidos = findViewById(R.id.btnListaPartidos);

        btnListaPartidos.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    ListaPartidosActivity.class
            );
            startActivity(intent);
        });
    }

    private void mostrarMensaje(String mensaje) {
        Toast.makeText(
                this,
                mensaje + " - Próximamente",
                Toast.LENGTH_SHORT
        ).show();
    }
}
