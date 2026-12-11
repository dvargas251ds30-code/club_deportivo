
package com.campeonato.clubapp;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class CampeonatoAdapter extends ArrayAdapter<Campeonato> {

    public CampeonatoAdapter(Context context, List<Campeonato> campeonatos) {
        super(context, android.R.layout.simple_list_item_1, campeonatos);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        TextView texto;

        if (convertView instanceof TextView) {
            texto = (TextView) convertView;
        } else {
            texto = new TextView(getContext());
        }

        Campeonato campeonato = getItem(position);

        if (campeonato != null) {
            texto.setText(
                    campeonato.getNombreCampeonato() +
                            "\nDeporte: " + campeonato.getDeporte() +
                            "\nCategoría: " + campeonato.getCategoria() +
                            "\nInicio: " + campeonato.getFechaInicio() +
                            "\nFinalización: " + campeonato.getFechaFin() +
                            "\nLugar: " + campeonato.getLugar() +
                            "\nEstado: " + campeonato.getEstado()
            );
        }

        texto.setTextSize(16);
        texto.setPadding(24, 20, 24, 20);

        return texto;
    }
}
