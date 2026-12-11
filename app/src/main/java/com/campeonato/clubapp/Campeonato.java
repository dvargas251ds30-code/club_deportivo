package com.campeonato.clubapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "campeonatos")
public class Campeonato {

    @PrimaryKey(autoGenerate = true)
    private int idCampeonato;

    private String nombreCampeonato;
    private String deporte;
    private String categoria;
    private String fechaInicio;
    private String fechaFin;
    private String lugar;
    private String estado;
    private boolean activo;

    public Campeonato(String nombreCampeonato, String deporte,
                      String categoria, String fechaInicio,
                      String fechaFin, String lugar) {

        this.nombreCampeonato = nombreCampeonato;
        this.deporte = deporte;
        this.categoria = categoria;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.lugar = lugar;
        this.estado = "Pendiente";
        this.activo = true;
    }

    public int getIdCampeonato() {
        return idCampeonato;
    }

    public void setIdCampeonato(int idCampeonato) {
        this.idCampeonato = idCampeonato;
    }

    public String getNombreCampeonato() {
        return nombreCampeonato;
    }

    public void setNombreCampeonato(String nombreCampeonato) {
        this.nombreCampeonato = nombreCampeonato;
    }

    public String getDeporte() {
        return deporte;
    }

    public void setDeporte(String deporte) {
        this.deporte = deporte;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}