package software.ulpgc.chess.backend.domain;

import java.util.List;

/** Hay jaque cuando una pieza rival llega a la casilla del rey. */
public class CheckDetector {
    public boolean isInCheck(Board board, PieceColor color) {
        List<Square> kingSquares = board.squaresOf(new Piece(color, PieceType.KING));
        return board.squaresOf(color.rival()).stream()
                .flatMap(square -> board.reachableSquaresFrom(square).stream())
                .anyMatch(kingSquares::contains);
    }
}
