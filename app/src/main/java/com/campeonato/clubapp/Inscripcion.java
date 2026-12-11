
package com.campeonato.clubapp;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "inscripciones",
        foreignKeys = {
                @ForeignKey(
                        entity = Equipo.class,
                        parentColumns = "idEquipo",
                        childColumns = "idEquipo",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = Campeonato.class,
                        parentColumns = "idCampeonato",
                        childColumns = "idCampeonato",
                        onDelete = ForeignKey.CASCADE
                )
        },
        indices = {
                @Index("idEquipo"),
                @Index("idCampeonato"),
                @Index(
                        value = {"idEquipo", "idCampeonato"},
                        unique = true
                )
        }
)
public class Inscripcion {

    @PrimaryKey(autoGenerate = true)
    private int idInscripcion;

    private int idEquipo;
    private int idCampeonato;
    private String fechaInscripcion;
    private String estado;

    public Inscripcion(int idEquipo, int idCampeonato,
                       String fechaInscripcion, String estado) {
        this.idEquipo = idEquipo;
        this.idCampeonato = idCampeonato;
        this.fechaInscripcion = fechaInscripcion;
        this.estado = estado;
    }

    public int getIdInscripcion() {
        return idInscripcion;
    }

    public void setIdInscripcion(int idInscripcion) {
        this.idInscripcion = idInscripcion;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public int getIdCampeonato() {
        return idCampeonato;
    }

    public void setIdCampeonato(int idCampeonato) {
        this.idCampeonato = idCampeonato;
    }

    public String getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(String fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}

