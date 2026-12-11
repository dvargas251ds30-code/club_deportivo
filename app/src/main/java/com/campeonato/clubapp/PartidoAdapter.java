

package com.campeonato.clubapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;
import java.util.Map;

public class PartidoAdapter extends ArrayAdapter<Partido> {

    private final Map<Integer, String> nombresEquipos;
    private final Map<Integer, String> nombresCampeonatos;

    public PartidoAdapter(
            Context context,
            List<Partido> partidos,
            Map<Integer, String> nombresEquipos,
            Map<Integer, String> nombresCampeonatos
    ) {
        super(context, 0, partidos);
        this.nombresEquipos = nombresEquipos;
        this.nombresCampeonatos = nombresCampeonatos;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(android.R.layout.simple_list_item_2, parent, false);
        }

        Partido partido = getItem(position);

        TextView textoPrincipal =
                convertView.findViewById(android.R.id.text1);

        TextView textoSecundario =
                convertView.findViewById(android.R.id.text2);

        if (partido != null) {

            String equipoLocal = nombresEquipos.getOrDefault(
                    partido.getIdEquipoLocal(), "Equipo no encontrado");

            String equipoVisitante = nombresEquipos.getOrDefault(
                    partido.getIdEquipoVisitante(), "Equipo no encontrado");

            String campeonato = nombresCampeonatos.getOrDefault(
                    partido.getIdCampeonato(), "Campeonato no encontrado");

            textoPrincipal.setText(
                    equipoLocal + " vs " + equipoVisitante
            );

            textoSecundario.setText(
                    "Campeonato: " + campeonato
                            + "\nFecha: " + partido.getFechaHora()
                            + "\nLugar: " + partido.getLugar()
                            + "\nResultado: " + partido.getGolesLocal()
                            + " - " + partido.getGolesVisitante()
                            + " | Estado: " + partido.getEstado()
            );
        }

        return convertView;
    }
}

