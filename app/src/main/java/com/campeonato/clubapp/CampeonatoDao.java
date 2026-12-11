package com.campeonato.clubapp;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.OnConflictStrategy;

import java.util.List;

@Dao
public interface CampeonatoDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    long insertarCampeonato(Campeonato campeonato);

    @Query("SELECT * FROM campeonatos ORDER BY nombreCampeonato ASC")
    List<Campeonato> obtenerTodos();

    @Query("SELECT * FROM campeonatos WHERE idCampeonato = :id")
    Campeonato buscarPorId(int id);

    @Query("SELECT * FROM campeonatos WHERE nombreCampeonato = :nombre LIMIT 1")
    Campeonato buscarPorNombre(String nombre);

    @Update
    int actualizarCampeonato(Campeonato campeonato);

    @Delete
    int eliminarCampeonato(Campeonato campeonato);

    @Query("SELECT * FROM campeonatos WHERE activo = 1 ORDER BY nombreCampeonato ASC")
    List<Campeonato> obtenerCampeonatosActivos();

    @Query("UPDATE campeonatos SET activo = :activo WHERE idCampeonato = :id")
    int cambiarEstado(int id, boolean activo);
}