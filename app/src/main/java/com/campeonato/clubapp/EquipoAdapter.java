package com.campeonato.clubapp;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class EquipoAdapter extends ArrayAdapter<Equipo> {

    public EquipoAdapter(Context context, List<Equipo> equipos) {
        super(context, android.R.layout.simple_list_item_1, equipos);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        TextView texto;

        if (convertView instanceof TextView) {
            texto = (TextView) convertView;
        } else {
            texto = new TextView(getContext());
        }

        Equipo equipo = getItem(position);

        if (equipo != null) {
            texto.setText(
                    equipo.getNombreEquipo() +
                            "\nCategoría: " + equipo.getCategoria() +
                            "\nCiudad: " + equipo.getCiudad() +
                            "\nDelegado: " + equipo.getNombreDelegado() +
                            "\nTeléfono: " + equipo.getTelefono()
            );
        }

        texto.setTextSize(16);
        texto.setPadding(24, 20, 24, 20);
        texto.setTypeface(null, Typeface.NORMAL);

        return texto;
    }
}