package software.ulpgc.chess.backend.domain;

import java.util.List;

/** Dice a qué casillas llega una pieza, sin mirar todavía si su rey queda en jaque. */
public interface PieceMovement {
    List<Square> reachableSquares(Board board, Square origin, PieceColor color);
}
