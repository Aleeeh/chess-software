# chess-software

Sistema de salas para jugar al ajedrez: proyecto de Ingeniería del Software 2 (ULPGC).

## Objetivo

Permitir que un usuario cree una sala, que otro se una a ella y que ambos jueguen una partida que quede registrada para consultarla después. El sistema tendrá un frontend y un backend separados, ambos con arquitectura hexagonal.

## Estado

Paso 5 de 15: el backend conoce todas las reglas de movimiento del ajedrez. Todavía no se puede jugar.

## Requisitos

Para ejecutar el proyecto basta con Docker Desktop.

Para desarrollarlo:

- JDK 21
- Maven (el que incluye IntelliJ IDEA es suficiente)

Maven descarga el resto: Javalin 7 como servidor web, slf4j-simple para los mensajes de registro y JUnit para las pruebas.

## Estructura

| Módulo | Qué hace | Clases principales |
|---|---|---|
| `backend` | Tendrá las salas, las reglas y las partidas. De momento conoce las reglas del juego | `Main`, `BackendConfiguration`, `JavalinHealthAdapter`, `Game`, `Board`, `PieceMovement`, `LegalMoveFinder` |
| `frontend` | Entrega la página web al navegador | `Main`, `FrontendConfiguration` |

La página está en `frontend/src/main/resources/public`.

## Movimiento de las piezas

Está en el paquete `domain` del backend, que solo usa Java. `Board` dice a qué casillas llega la pieza de una casilla, y cada forma de mover es una clase que implementa `PieceMovement`:

| Clase | Piezas | Cómo se mueven |
|---|---|---|
| `SlidingPieceMovement` | Torre, alfil y dama | En línea, hasta que otra pieza les corta el paso |
| `SteppingPieceMovement` | Rey y caballo | Un único paso o salto |
| `PawnMovement` | Peón | Avanza recto y captura en diagonal |

## Turnos, jaque y final de la partida

`Game` solo acepta jugadas legales de quien tiene el turno. Se apoya en tres clases, cada una con una tarea:

| Clase | Qué responde |
|---|---|
| `CheckDetector` | ¿Alguna pieza rival llega a la casilla del rey? |
| `LegalMoveFinder` | ¿Qué jugadas no dejan al propio rey en jaque? Las prueba en una copia del tablero |
| `GameEndDetector` | ¿Ha terminado? Sin jugadas legales y con jaque es mate; sin jaque, ahogado |

## Jugadas especiales

`LegalMoveFinder` recibe una lista de `MoveFinder`, uno por cada tipo de jugada. Añadir un tipo nuevo es escribir otra clase, sin cambiar las que ya existen:

| Clase | Jugadas que busca |
|---|---|
| `OrdinaryMoveFinder` | Las de cada pieza, con la promoción del peón a dama, torre, alfil o caballo |
| `EnPassantFinder` | La captura al paso, solo justo después del avance de dos casillas |
| `CastlingFinder` | El enroque corto y el largo |

`MoveExecutor` aplica la jugada al tablero: mueve también la torre en el enroque, retira el peón capturado al paso y cambia el peón que promociona.

## Cómo se comprueban las reglas

`KnownMoveCountTest` cuenta todas las secuencias de jugadas desde cuatro posiciones y las compara con los [valores publicados](https://www.chessprogramming.org/Perft_Results). Por ejemplo, desde el inicio hay 20, 400 y 8902 secuencias de una, dos y tres jugadas.

## Límites de las reglas

No hay tablas por triple repetición, por la regla de las 50 jugadas, por material insuficiente ni por acuerdo.

## Ejecutar con Docker

Con Docker Desktop abierto, en la carpeta del proyecto:

```bash
docker compose up --build
```

- La página se abre en <http://localhost:8080>.
- El backend responde `OK` en <http://localhost:7070/health>.

Para pararlo, pulsa `Ctrl + C` y ejecuta `docker compose down`.

| Contenedor | Qué ejecuta | Puerto |
|---|---|---|
| `backend` | El programa Java, compilado dentro de Docker | 7070 |
| `frontend` | NGINX, que entrega los archivos de la página | 8080 |

El frontend espera a que el backend responda en `/health` antes de arrancar.

## Ejecutar desde IntelliJ IDEA

Sirve para desarrollar y depurar. Para antes los contenedores, porque usan los mismos puertos.

Abre la clase `Main` de cada módulo y pulsa el botón verde de ejecutar. También se puede hacer desde la terminal, con una ventana para cada aplicación:

```bash
mvn compile exec:java -pl backend
```

```bash
mvn compile exec:java -pl frontend
```

## Compilar y pasar las pruebas

```bash
mvn verify
```

## Configuración

Al ejecutar sin Docker, los puertos se pueden cambiar con variables de entorno:

| Variable | Valor por defecto |
|---|---|
| `CHESS_BACKEND_PORT` | `7070` |
| `CHESS_FRONTEND_PORT` | `8080` |

## Flujo de trabajo

- `main` contiene la versión final evaluable y `develop` reúne el trabajo en curso.
- Cada paso se hace en una rama `feature/...` y se integra en `develop` con `git merge --no-ff`, que deja un commit de unión por cada paso.
- Cada vez que se sube una rama, GitHub Actions ejecuta `mvn verify` y levanta el proyecto con Docker Compose.
