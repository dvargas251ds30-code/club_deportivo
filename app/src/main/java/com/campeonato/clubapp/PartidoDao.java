
package com.campeonato.clubapp;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PartidoDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    long insertarPartido(Partido partido);

    @Query("SELECT * FROM partidos ORDER BY fechaHora ASC")
    List<Partido> obtenerTodos();

    @Query("SELECT * FROM partidos WHERE idPartido = :id")
    Partido buscarPorId(int id);

    @Query("SELECT * FROM partidos WHERE idCampeonato = :idCampeonato ORDER BY fechaHora ASC")
    List<Partido> obtenerPorCampeonato(int idCampeonato);

    @Query("SELECT * FROM partidos WHERE idEquipoLocal = :idEquipo OR idEquipoVisitante = :idEquipo ORDER BY fechaHora ASC")
    List<Partido> obtenerPorEquipo(int idEquipo);

    @Update
    int actualizarPartido(Partido partido);

    @Delete
    int eliminarPartido(Partido partido);

    @Query("UPDATE partidos SET golesLocal = :golesLocal, golesVisitante = :golesVisitante, estado = 'Finalizado' WHERE idPartido = :id")
    int actualizarResultado(int id, int golesLocal, int golesVisitante);

    @Query("SELECT * FROM partidos WHERE estado = :estado ORDER BY fechaHora ASC")
    List<Partido> obtenerPorEstado(String estado);
}
