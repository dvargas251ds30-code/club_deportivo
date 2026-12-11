
package com.campeonato.clubapp;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface InscripcionDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    long insertarInscripcion(Inscripcion inscripcion);

    @Query("SELECT * FROM inscripciones ORDER BY fechaInscripcion DESC")
    List<Inscripcion> obtenerTodas();

    @Query("SELECT * FROM inscripciones WHERE idInscripcion = :id")
    Inscripcion buscarPorId(int id);

    @Query("SELECT * FROM inscripciones WHERE idEquipo = :idEquipo")
    List<Inscripcion> obtenerPorEquipo(int idEquipo);

    @Query("SELECT * FROM inscripciones WHERE idCampeonato = :idCampeonato")
    List<Inscripcion> obtenerPorCampeonato(int idCampeonato);

    @Update
    int actualizarInscripcion(Inscripcion inscripcion);

    @Delete
    int eliminarInscripcion(Inscripcion inscripcion);

    @Query("UPDATE inscripciones SET estado = :estado WHERE idInscripcion = :id")
    int cambiarEstado(int id, String estado);
}
