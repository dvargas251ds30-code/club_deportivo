
package com.campeonato.clubapp;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.OnConflictStrategy;

import java.util.List;

@Dao
public interface UsuarioDao {


    @Insert(onConflict = OnConflictStrategy.ABORT)
    long insertarUsuario(Usuario usuario);


    @Query("SELECT * FROM usuarios ORDER BY nombres ASC")
    List<Usuario> obtenerTodos();


    @Query("SELECT * FROM usuarios WHERE idUsuario = :id")
    Usuario buscarPorId(int id);


    @Query("SELECT * FROM usuarios WHERE correo = :correo LIMIT 1")
    Usuario buscarPorCorreo(String correo);


    @Query("SELECT COUNT(*) FROM usuarios WHERE correo = :correo")
    int contarPorCorreo(String correo);


    @Update
    int actualizarUsuario(Usuario usuario);


    @Delete
    int eliminarUsuario(Usuario usuario);


    @Query("SELECT * FROM usuarios WHERE activo = 1 ORDER BY nombres ASC")
    List<Usuario> obtenerUsuariosActivos();


    @Query("UPDATE usuarios SET activo = :activo WHERE idUsuario = :id")
    int cambiarEstado(int id, boolean activo);

    @Query("SELECT * FROM usuarios WHERE correo = :correo AND activo = 1 LIMIT 1")
    Usuario buscarUsuarioParaLogin(String correo);


}
