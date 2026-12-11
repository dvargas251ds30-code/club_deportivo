# 🏆 ClubApp - Sistema de Gestión de Club Deportivo

**ClubApp** es una aplicación móvil Android desarrollada para administrar de forma integral torneos, campeonatos deportivos, equipos, jugadores, inscripciones, partidos y tablas de posiciones.

---

## 🚀 Características Principales

- 🔐 **Autenticación y Gestión de Usuarios:**
  - Control de acceso con inicio de sesión.
  - Administración de usuarios y roles del sistema.

- 🏆 **Gestión de Campeonatos:**
  - Creación y administración de torneos/campeonatos deportivos.
  - Consulta de estadísticas generales por campeonato.

- 🛡️ **Gestión de Equipos:**
  - Registro y edición de equipos deportivos.
  - Asociación de equipos a campeonatos.

- ⚽ **Gestión de Jugadores:**
  - Registro de jugadores y vinculación a sus respectivos equipos.

- 📝 **Inscripciones:**
  - Registro y control de inscripciones de equipos a torneos.

- 📅 **Partidos y Resultados:**
  - Programación y lista de encuentros deportivos.
  - Registro y actualización de marcadores y estado del partido.

- 📊 **Tabla de Posiciones:**
  - Cálculo automático de la tabla de posiciones por campeonato.
  - Estadísticas de partidos jugados, ganados, empatados, perdidos y puntos.

---

## 🛠️ Tecnologías Utilizadas

- **Lenguaje:** Java / Android SDK
- **Persistencia de Datos:** SQLite / Pattern DAO (`ClubAppDatabase`, `UsuarioDao`, `CampeonatoDao`, `EquipoDao`, `JugadorDao`, `InscripcionDao`, `PartidoDao`)
- **Interfaz de Usuario (UI):** XML Layouts, Material Components, RecyclerViews & Adapters personalizados
- **Entorno de Desarrollo:** Android Studio & Gradle

---

## 📱 Requisitos e Instalación

### Requisitos Previos
- **Android Studio:** versión Ladybug (2024.2.1) o superior.
- **JDK:** Java 11 o superior.
- **Android SDK:** API 24 (Android 7.0) o superior.

### Instalación Local
1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/dvargas251ds30-code/club_deportivo.git
   cd club_deportivo
   ```

2. **Abrir el proyecto:**
   - Abre **Android Studio**, selecciona **Open** y elige la carpeta del proyecto.

3. **Ejecutar la App:**
   - Conecta un dispositivo físico o ejecuta un emulador Android (AVD).
   - Haz clic en **Run** (`Shift + F10`).

---

## 📁 Estructura del Código

```text
com.campeonato.clubapp/
├── LoginActivity.java                    # Control de acceso e inicio de sesión
├── MainActivity.java                     # Panel de control / Menú principal
├── CampeonatosActivity.java              # Registro y edición de campeonatos
├── EquiposActivity.java                  # Registro y edición de equipos
├── JugadoresActivity.java                # Registro y edición de jugadores
├── InscripcionesActivity.java            # Gestión de inscripciones
├── PartidosActivity.java                 # Programación de partidos
├── ResultadoPartidoActivity.java         # Registro de resultados/marcadores
├── TablaPosicionesActivity.java          # Visualización de la tabla de posiciones
├── EstadisticasCampeonatoActivity.java   # Estadísticas del campeonato
├── ClubAppDatabase.java                  # Gestor centralizado de base de datos
└── ...                                   # Adapters, DAOs y Clases de Modelo
```

---

## ✒️ Autor

Desarrollado para la gestión de campeonatos deportivos en Android.
