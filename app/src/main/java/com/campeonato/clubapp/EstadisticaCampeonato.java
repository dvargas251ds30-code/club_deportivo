
package com.campeonato.clubapp;

public class EstadisticaCampeonato {

    private int totalEquipos;
    private int totalPartidos;
    private int partidosFinalizados;
    private int partidosPendientes;
    private int totalGoles;
    private String equipoMasGanador;

    public EstadisticaCampeonato() {
        totalEquipos = 0;
        totalPartidos = 0;
        partidosFinalizados = 0;
        partidosPendientes = 0;
        totalGoles = 0;
        equipoMasGanador = "Sin datos";
    }

    public int getTotalEquipos() {
        return totalEquipos;
    }

    public void setTotalEquipos(int totalEquipos) {
        this.totalEquipos = totalEquipos;
    }

    public int getTotalPartidos() {
        return totalPartidos;
    }

    public void setTotalPartidos(int totalPartidos) {
        this.totalPartidos = totalPartidos;
    }

    public int getPartidosFinalizados() {
        return partidosFinalizados;
    }

    public void setPartidosFinalizados(int partidosFinalizados) {
        this.partidosFinalizados = partidosFinalizados;
    }

    public int getPartidosPendientes() {
        return partidosPendientes;
    }

    public void setPartidosPendientes(int partidosPendientes) {
        this.partidosPendientes = partidosPendientes;
    }

    public int getTotalGoles() {
        return totalGoles;
    }

    public void setTotalGoles(int totalGoles) {
        this.totalGoles = totalGoles;
    }

    public String getEquipoMasGanador() {
        return equipoMasGanador;
    }

    public void setEquipoMasGanador(String equipoMasGanador) {
        this.equipoMasGanador = equipoMasGanador;
    }
}
