
package com.campeonato.clubapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class PosicionEquipoAdapter extends ArrayAdapter<PosicionEquipo> {

    public PosicionEquipoAdapter(
            Context context,
            List<PosicionEquipo> posiciones) {

        super(context, 0, posiciones);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(
                    android.R.layout.simple_list_item_2,
                    parent,
                    false
            );
        }

        PosicionEquipo equipo = getItem(position);

        TextView textoPrincipal =
                convertView.findViewById(android.R.id.text1);

        TextView textoSecundario =
                convertView.findViewById(android.R.id.text2);

        if (equipo != null) {

            textoPrincipal.setText(
                    (position + 1) + ". " + equipo.getNombreEquipo()
                            + " - " + equipo.getPuntos() + " puntos"
            );

            textoSecundario.setText(
                    "PJ: " + equipo.getPartidosJugados()
                            + " | PG: " + equipo.getPartidosGanados()
                            + " | PE: " + equipo.getPartidosEmpatados()
                            + " | PP: " + equipo.getPartidosPerdidos()
                            + "\nGF: " + equipo.getGolesFavor()
                            + " | GC: " + equipo.getGolesContra()
                            + " | DG: " + equipo.getDiferenciaGoles()
            );
        }

        return convertView;
    }
}
