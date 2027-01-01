package software.ulpgc.chess.backend.domain;

import java.util.List;

public record Piece(PieceColor color, PieceType type) {
    List<Square> reachableSquares(Board board, Square origin) {
        return type.reachableSquares(board, origin, color);
    }
}
