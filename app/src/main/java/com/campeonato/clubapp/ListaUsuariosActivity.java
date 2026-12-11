
package com.campeonato.clubapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ListaUsuariosActivity extends AppCompatActivity {

    private TextView txtTotalUsuarios;
    private EditText edtBuscarUsuario;
    private RecyclerView rvUsuarios;
    private Button btnNuevoUsuario, btnVolverLista;

    private UsuarioAdapter adapter;
    private List<Usuario> todosUsuarios = new ArrayList<>();

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_usuarios);

        txtTotalUsuarios = findViewById(R.id.txtTotalUsuarios);
        edtBuscarUsuario = findViewById(R.id.edtBuscarUsuario);
        rvUsuarios = findViewById(R.id.rvUsuarios);
        btnNuevoUsuario = findViewById(R.id.btnNuevoUsuario);
        btnVolverLista = findViewById(R.id.btnVolverLista);

        rvUsuarios.setLayoutManager(new LinearLayoutManager(this));

        adapter = new UsuarioAdapter(new ArrayList<>());
        rvUsuarios.setAdapter(adapter);

        btnNuevoUsuario.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ListaUsuariosActivity.this,
                    UsuariosActivity.class
            );
            startActivity(intent);
        });

        btnVolverLista.setOnClickListener(v -> finish());

        edtBuscarUsuario.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {
                filtrarUsuarios(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarUsuarios();
    }

    private void cargarUsuarios() {
        executor.execute(() -> {
            UsuarioDao dao = ClubAppDatabase
                    .getDatabase(getApplicationContext())
                    .usuarioDao();

            List<Usuario> resultado = dao.obtenerTodos();

            runOnUiThread(() -> {
                todosUsuarios = new ArrayList<>(resultado);

                txtTotalUsuarios.setText(
                        "Usuarios registrados: " + todosUsuarios.size()
                );

                filtrarUsuarios(edtBuscarUsuario.getText().toString());
            });
        });
    }

    private void filtrarUsuarios(String texto) {
        String busqueda = texto.toLowerCase(Locale.ROOT).trim();

        List<Usuario> filtrados = new ArrayList<>();

        for (Usuario usuario : todosUsuarios) {
            String nombre = usuario.getNombres() == null
                    ? "" : usuario.getNombres();

            String apellido = usuario.getApellidos() == null
                    ? "" : usuario.getApellidos();

            String correo = usuario.getCorreo() == null
                    ? "" : usuario.getCorreo();

            String rol = usuario.getRol() == null
                    ? "" : usuario.getRol();

            String datos = (nombre + " " + apellido + " "
                    + correo + " " + rol).toLowerCase(Locale.ROOT);

            if (datos.contains(busqueda)) {
                filtrados.add(usuario);
            }
        }

        adapter.actualizarLista(filtrados);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
