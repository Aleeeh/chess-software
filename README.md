# chess-software

Sistema de salas para jugar al ajedrez: proyecto de Ingeniería del Software 2 (ULPGC).

## Objetivo

Permitir que un usuario cree una sala, que otro se una a ella y que ambos jueguen una partida que quede registrada para consultarla después. El sistema tendrá un frontend y un backend separados, ambos con arquitectura hexagonal.

## Estado

Paso 1 de 15: las dos aplicaciones arrancan por separado. Todavía no se puede jugar.

## Requisitos

- JDK 21
- Maven (el que incluye IntelliJ IDEA es suficiente)

Maven descarga el resto: Javalin 7 como servidor web, slf4j-simple para los mensajes de registro y JUnit para las pruebas.

## Estructura

| Módulo | Qué hace | Clases principales |
|---|---|---|
| `backend` | Tendrá las salas, las reglas y las partidas. De momento informa de que está en marcha | `Main`, `BackendConfiguration`, `JavalinHealthAdapter` |
| `frontend` | Entrega la página web al navegador | `Main`, `FrontendConfiguration` |

La página está en `frontend/src/main/resources/public`.

## Compilar y pasar las pruebas

```bash
mvn verify
```

## Ejecutar

En IntelliJ IDEA, abre la clase `Main` de cada módulo y pulsa el botón verde de ejecutar.

Desde la terminal, en la carpeta del proyecto y con una ventana para cada aplicación:

```bash
mvn compile exec:java -pl backend
```

```bash
mvn compile exec:java -pl frontend
```

Después:

- La página se abre en <http://localhost:8080>.
- El backend responde `OK` en <http://localhost:7070/health>.

## Configuración

Los puertos se pueden cambiar con variables de entorno:

| Variable | Valor por defecto |
|---|---|
| `CHESS_BACKEND_PORT` | `7070` |
| `CHESS_FRONTEND_PORT` | `8080` |

## Flujo de trabajo

- `main` contiene la versión final evaluable y `develop` reúne el trabajo en curso.
- Cada paso se hace en una rama `feature/...` y se integra en `develop` con `git merge --no-ff`, que deja un commit de unión por cada paso.
- GitHub Actions ejecuta `mvn verify` cada vez que se sube una rama.
