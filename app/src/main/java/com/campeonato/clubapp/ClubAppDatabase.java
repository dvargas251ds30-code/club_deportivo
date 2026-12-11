

package com.campeonato.clubapp;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.annotation.NonNull;

@Database(
        entities = {
                Usuario.class,
                Equipo.class,
                Campeonato.class,
                Jugador.class,
                Inscripcion.class,
                Partido.class
        },
        version = 6,
        exportSchema = false
)
public abstract class ClubAppDatabase extends RoomDatabase {

    public abstract UsuarioDao usuarioDao();
    public abstract PartidoDao partidoDao();
    public abstract InscripcionDao inscripcionDao();

    public abstract EquipoDao equipoDao();

    public abstract CampeonatoDao campeonatoDao();

    public abstract JugadorDao jugadorDao();

    private static volatile ClubAppDatabase INSTANCE;

    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            database.execSQL(
                    "CREATE TABLE IF NOT EXISTS equipos (" +
                            "idEquipo INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "nombreEquipo TEXT, " +
                            "nombreDelegado TEXT, " +
                            "telefono TEXT, " +
                            "correo TEXT, " +
                            "categoria TEXT, " +
                            "ciudad TEXT, " +
                            "activo INTEGER NOT NULL)"
            );
        }
    };

    static final Migration MIGRATION_2_3 = new Migration(2, 3) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            database.execSQL(
                    "CREATE TABLE IF NOT EXISTS campeonatos (" +
                            "idCampeonato INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "nombreCampeonato TEXT, " +
                            "deporte TEXT, " +
                            "categoria TEXT, " +
                            "fechaInicio TEXT, " +
                            "fechaFin TEXT, " +
                            "lugar TEXT, " +
                            "estado TEXT, " +
                            "activo INTEGER NOT NULL)"
            );
        }
    };

    static final Migration MIGRATION_3_4 = new Migration(3, 4) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            database.execSQL(
                    "CREATE TABLE IF NOT EXISTS jugadores (" +
                            "idJugador INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "nombres TEXT, " +
                            "apellidos TEXT, " +
                            "documento TEXT, " +
                            "numeroCamiseta INTEGER NOT NULL, " +
                            "posicion TEXT, " +
                            "idEquipo INTEGER, " +
                            "activo INTEGER NOT NULL, " +
                            "FOREIGN KEY(idEquipo) REFERENCES equipos(idEquipo) " +
                            "ON UPDATE NO ACTION ON DELETE SET NULL)"
            );

            database.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_jugadores_idEquipo " +
                            "ON jugadores(idEquipo)"
            );
        }
    };

    static final Migration MIGRATION_4_5 = new Migration(4, 5) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {

            database.execSQL(
                    "CREATE TABLE IF NOT EXISTS inscripciones (" +
                            "idInscripcion INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "idEquipo INTEGER NOT NULL, " +
                            "idCampeonato INTEGER NOT NULL, " +
                            "fechaInscripcion TEXT, " +
                            "estado TEXT, " +
                            "FOREIGN KEY(idEquipo) REFERENCES equipos(idEquipo) " +
                            "ON UPDATE NO ACTION ON DELETE CASCADE, " +
                            "FOREIGN KEY(idCampeonato) REFERENCES campeonatos(idCampeonato) " +
                            "ON UPDATE NO ACTION ON DELETE CASCADE)"
            );

            database.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_inscripciones_idEquipo " +
                            "ON inscripciones(idEquipo)"
            );

            database.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_inscripciones_idCampeonato " +
                            "ON inscripciones(idCampeonato)"
            );

            database.execSQL(
                    "CREATE UNIQUE INDEX IF NOT EXISTS " +
                            "index_inscripciones_idEquipo_idCampeonato " +
                            "ON inscripciones(idEquipo, idCampeonato)"
            );
        }
    };

    static final Migration MIGRATION_5_6 = new Migration(5, 6) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {

            database.execSQL(
                    "CREATE TABLE IF NOT EXISTS partidos (" +
                            "idPartido INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "idCampeonato INTEGER NOT NULL, " +
                            "idEquipoLocal INTEGER NOT NULL, " +
                            "idEquipoVisitante INTEGER NOT NULL, " +
                            "fechaHora TEXT, " +
                            "lugar TEXT, " +
                            "golesLocal INTEGER NOT NULL, " +
                            "golesVisitante INTEGER NOT NULL, " +
                            "estado TEXT, " +
                            "FOREIGN KEY(idCampeonato) REFERENCES campeonatos(idCampeonato) " +
                            "ON UPDATE NO ACTION ON DELETE CASCADE, " +
                            "FOREIGN KEY(idEquipoLocal) REFERENCES equipos(idEquipo) " +
                            "ON UPDATE NO ACTION ON DELETE CASCADE, " +
                            "FOREIGN KEY(idEquipoVisitante) REFERENCES equipos(idEquipo) " +
                            "ON UPDATE NO ACTION ON DELETE CASCADE)"
            );

            database.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_partidos_idCampeonato " +
                            "ON partidos(idCampeonato)"
            );

            database.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_partidos_idEquipoLocal " +
                            "ON partidos(idEquipoLocal)"
            );

            database.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_partidos_idEquipoVisitante " +
                            "ON partidos(idEquipoVisitante)"
            );
        }
    };

    public static ClubAppDatabase getDatabase(Context context) {

        if (INSTANCE == null) {
            synchronized (ClubAppDatabase.class) {

                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    ClubAppDatabase.class,
                                    "clubapp_database"
                            )
                            .addMigrations(
                                    MIGRATION_1_2,
                                    MIGRATION_2_3,
                                    MIGRATION_3_4,
                                    MIGRATION_4_5,
                                    MIGRATION_5_6
                            )
                            .build();
                }
            }
        }

        return INSTANCE;
    }
}
