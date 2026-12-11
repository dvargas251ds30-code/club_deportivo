
package com.campeonato.clubapp;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class JugadorAdapter extends ArrayAdapter<Jugador> {

    public JugadorAdapter(Context context, List<Jugador> jugadores) {
        super(context, android.R.layout.simple_list_item_1, jugadores);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        TextView texto = (TextView) super.getView(position, convertView, parent);

        Jugador jugador = getItem(position);

        if (jugador != null) {
            texto.setText(
                    jugador.getNombres() + " " + jugador.getApellidos()
                            + "\nDocumento: " + jugador.getDocumento()
                            + "\nCamiseta: " + jugador.getNumeroCamiseta()
                            + "\nPosición: " + jugador.getPosicion()
            );
            texto.setPadding(20, 20, 20, 20);
        }

        return texto;
    }
}
