
package com.campeonato.clubapp;

public class PosicionEquipo {

    private int idEquipo;
    private String nombreEquipo;

    private int partidosJugados;
    private int partidosGanados;
    private int partidosEmpatados;
    private int partidosPerdidos;

    private int golesFavor;
    private int golesContra;
    private int diferenciaGoles;
    private int puntos;

    public PosicionEquipo(int idEquipo, String nombreEquipo) {
        this.idEquipo = idEquipo;
        this.nombreEquipo = nombreEquipo;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public int getPartidosJugados() {
        return partidosJugados;
    }

    public int getPartidosGanados() {
        return partidosGanados;
    }

    public int getPartidosEmpatados() {
        return partidosEmpatados;
    }

    public int getPartidosPerdidos() {
        return partidosPerdidos;
    }

    public int getGolesFavor() {
        return golesFavor;
    }

    public int getGolesContra() {
        return golesContra;
    }

    public int getDiferenciaGoles() {
        return diferenciaGoles;
    }

    public int getPuntos() {
        return puntos;
    }

    public void registrarPartido(int golesAnotados, int golesRecibidos) {

        partidosJugados++;

        golesFavor += golesAnotados;
        golesContra += golesRecibidos;

        diferenciaGoles = golesFavor - golesContra;

        if (golesAnotados > golesRecibidos) {
            partidosGanados++;
            puntos += 3;

        } else if (golesAnotados == golesRecibidos) {
            partidosEmpatados++;
            puntos += 1;

        } else {
            partidosPerdidos++;
        }
    }
}

