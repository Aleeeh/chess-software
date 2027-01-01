package software.ulpgc.chess.backend.domain;

import java.util.List;

/** Busca un tipo de jugada, sin mirar todavía si el propio rey queda en jaque. */
public interface MoveFinder {
    List<Move> movesIn(GamePosition position);
}
