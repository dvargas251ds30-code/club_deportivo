
package com.campeonato.clubapp;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "jugadores",
        foreignKeys = {
                @ForeignKey(
                        entity = Equipo.class,
                        parentColumns = "idEquipo",
                        childColumns = "idEquipo",
                        onDelete = ForeignKey.SET_NULL
                )
        },
        indices = {@Index("idEquipo")}
)
public class Jugador {

    @PrimaryKey(autoGenerate = true)
    private int idJugador;

    private String nombres;
    private String apellidos;
    private String documento;
    private int numeroCamiseta;
    private String posicion;
    private Integer idEquipo;
    private boolean activo;

    public Jugador(String nombres, String apellidos,
                   String documento, int numeroCamiseta,
                   String posicion, Integer idEquipo) {

        this.nombres = nombres;
        this.apellidos = apellidos;
        this.documento = documento;
        this.numeroCamiseta = numeroCamiseta;
        this.posicion = posicion;
        this.idEquipo = idEquipo;
        this.activo = true;
    }

    public int getIdJugador() {
        return idJugador;
    }

    public void setIdJugador(int idJugador) {
        this.idJugador = idJugador;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public int getNumeroCamiseta() {
        return numeroCamiseta;
    }

    public void setNumeroCamiseta(int numeroCamiseta) {
        this.numeroCamiseta = numeroCamiseta;
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public Integer getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(Integer idEquipo) {
        this.idEquipo = idEquipo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
