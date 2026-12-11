
package com.campeonato.clubapp;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.OnConflictStrategy;

import java.util.List;

@Dao
public interface EquipoDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    long insertarEquipo(Equipo equipo);

    @Query("SELECT * FROM equipos ORDER BY nombreEquipo ASC")
    List<Equipo> obtenerTodos();

    @Query("SELECT * FROM equipos WHERE idEquipo = :id")
    Equipo buscarPorId(int id);

    @Query("SELECT * FROM equipos WHERE nombreEquipo = :nombre LIMIT 1")
    Equipo buscarPorNombre(String nombre);

    @Update
    int actualizarEquipo(Equipo equipo);

    @Delete
    int eliminarEquipo(Equipo equipo);

    @Query("SELECT * FROM equipos WHERE activo = 1 ORDER BY nombreEquipo ASC")
    List<Equipo> obtenerEquiposActivos();

    @Query("UPDATE equipos SET activo = :activo WHERE idEquipo = :id")
    int cambiarEstado(int id, boolean activo);
}
