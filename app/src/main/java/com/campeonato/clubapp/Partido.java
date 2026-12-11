
package com.campeonato.clubapp;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "partidos",
        foreignKeys = {
                @ForeignKey(
                        entity = Campeonato.class,
                        parentColumns = "idCampeonato",
                        childColumns = "idCampeonato",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = Equipo.class,
                        parentColumns = "idEquipo",
                        childColumns = "idEquipoLocal",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = Equipo.class,
                        parentColumns = "idEquipo",
                        childColumns = "idEquipoVisitante",
                        onDelete = ForeignKey.CASCADE
                )
        },
        indices = {
                @Index("idCampeonato"),
                @Index("idEquipoLocal"),
                @Index("idEquipoVisitante")
        }
)
public class Partido {

    @PrimaryKey(autoGenerate = true)
    private int idPartido;

    private int idCampeonato;
    private int idEquipoLocal;
    private int idEquipoVisitante;

    private String fechaHora;
    private String lugar;

    private int golesLocal;
    private int golesVisitante;

    private String estado;

    public Partido(int idCampeonato, int idEquipoLocal,
                   int idEquipoVisitante, String fechaHora,
                   String lugar) {

        this.idCampeonato = idCampeonato;
        this.idEquipoLocal = idEquipoLocal;
        this.idEquipoVisitante = idEquipoVisitante;
        this.fechaHora = fechaHora;
        this.lugar = lugar;
        this.golesLocal = 0;
        this.golesVisitante = 0;
        this.estado = "Programado";
    }

    public int getIdPartido() {
        return idPartido;
    }

    public void setIdPartido(int idPartido) {
        this.idPartido = idPartido;
    }

    public int getIdCampeonato() {
        return idCampeonato;
    }

    public void setIdCampeonato(int idCampeonato) {
        this.idCampeonato = idCampeonato;
    }

    public int getIdEquipoLocal() {
        return idEquipoLocal;
    }

    public void setIdEquipoLocal(int idEquipoLocal) {
        this.idEquipoLocal = idEquipoLocal;
    }

    public int getIdEquipoVisitante() {
        return idEquipoVisitante;
    }

    public void setIdEquipoVisitante(int idEquipoVisitante) {
        this.idEquipoVisitante = idEquipoVisitante;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(int golesLocal) {
        this.golesLocal = golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }

    public void setGolesVisitante(int golesVisitante) {
        this.golesVisitante = golesVisitante;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
