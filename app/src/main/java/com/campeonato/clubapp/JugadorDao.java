
package com.campeonato.clubapp;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.OnConflictStrategy;

import java.util.List;

@Dao
public interface JugadorDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    long insertarJugador(Jugador jugador);

    @Query("SELECT * FROM jugadores ORDER BY apellidos ASC, nombres ASC")
    List<Jugador> obtenerTodos();

    @Query("SELECT * FROM jugadores WHERE idJugador = :id")
    Jugador buscarPorId(int id);

    @Query("SELECT * FROM jugadores WHERE documento = :documento LIMIT 1")
    Jugador buscarPorDocumento(String documento);

    @Query("SELECT * FROM jugadores WHERE idEquipo = :idEquipo ORDER BY apellidos ASC")
    List<Jugador> obtenerPorEquipo(int idEquipo);

    @Update
    int actualizarJugador(Jugador jugador);

    @Delete
    int eliminarJugador(Jugador jugador);

    @Query("SELECT * FROM jugadores WHERE activo = 1 ORDER BY apellidos ASC")
    List<Jugador> obtenerJugadoresActivos();

    @Query("UPDATE jugadores SET activo = :activo WHERE idJugador = :id")
    int cambiarEstado(int id, boolean activo);
}
