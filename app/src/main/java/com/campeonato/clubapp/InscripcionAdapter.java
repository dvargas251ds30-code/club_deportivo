
package com.campeonato.clubapp;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class InscripcionAdapter extends ArrayAdapter<Inscripcion> {

    public InscripcionAdapter(Context context, List<Inscripcion> inscripciones) {
        super(context, android.R.layout.simple_list_item_1, inscripciones);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        TextView texto = (TextView) super.getView(position, convertView, parent);

        Inscripcion inscripcion = getItem(position);

        if (inscripcion != null) {
            texto.setText(
                    "Equipo ID: " + inscripcion.getIdEquipo()
                            + "\nCampeonato ID: " + inscripcion.getIdCampeonato()
                            + "\nFecha: " + inscripcion.getFechaInscripcion()
                            + "\nEstado: " + inscripcion.getEstado()
            );

            texto.setPadding(20, 20, 20, 20);
        }

        return texto;
    }
}
