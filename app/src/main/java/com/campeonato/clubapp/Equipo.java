
package com.campeonato.clubapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "equipos")
public class Equipo {

    @PrimaryKey(autoGenerate = true)
    private int idEquipo;

    private String nombreEquipo;
    private String nombreDelegado;
    private String telefono;
    private String correo;
    private String categoria;
    private String ciudad;
    private boolean activo;

    public Equipo(
            String nombreEquipo,
            String nombreDelegado,
            String telefono,
            String correo,
            String categoria,
            String ciudad
    ) {
        this.nombreEquipo = nombreEquipo;
        this.nombreDelegado = nombreDelegado;
        this.telefono = telefono;
        this.correo = correo;
        this.categoria = categoria;
        this.ciudad = ciudad;
        this.activo = true;
    }

    public int getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(int idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public String getNombreDelegado() {
        return nombreDelegado;
    }

    public void setNombreDelegado(String nombreDelegado) {
        this.nombreDelegado = nombreDelegado;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
