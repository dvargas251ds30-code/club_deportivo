
package com.campeonato.clubapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class UsuarioAdapter extends RecyclerView.Adapter<UsuarioAdapter.UsuarioViewHolder> {

    private List<Usuario> listaUsuarios = new ArrayList<>();

    public UsuarioAdapter(List<Usuario> usuarios) {
        this.listaUsuarios = new ArrayList<>(usuarios);
    }

    @NonNull
    @Override
    public UsuarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_usuario, parent, false);

        return new UsuarioViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull UsuarioViewHolder holder, int position) {
        Usuario usuario = listaUsuarios.get(position);

        holder.txtNombre.setText(
                usuario.getNombres() + " " + usuario.getApellidos()
        );

        holder.txtCorreo.setText(usuario.getCorreo());
        holder.txtRol.setText("ROL: " + usuario.getRol());

        if (usuario.isActivo()) {
            holder.txtEstado.setText("Estado: ACTIVO");
            holder.txtEstado.setTextColor(0xFF15803D);
        } else {
            holder.txtEstado.setText("Estado: INACTIVO");
            holder.txtEstado.setTextColor(0xFFDC2626);
        }
    }

    @Override
    public int getItemCount() {
        return listaUsuarios.size();
    }

    public void actualizarLista(List<Usuario> nuevaLista) {
        listaUsuarios.clear();
        listaUsuarios.addAll(nuevaLista);
        notifyDataSetChanged();
    }

    static class UsuarioViewHolder extends RecyclerView.ViewHolder {

        TextView txtNombre;
        TextView txtCorreo;
        TextView txtRol;
        TextView txtEstado;

        public UsuarioViewHolder(@NonNull View itemView) {
            super(itemView);

            txtNombre = itemView.findViewById(R.id.txtNombreUsuario);
            txtCorreo = itemView.findViewById(R.id.txtCorreoUsuario);
            txtRol = itemView.findViewById(R.id.txtRolUsuario);
            txtEstado = itemView.findViewById(R.id.txtEstadoUsuario);
        }
    }
}

