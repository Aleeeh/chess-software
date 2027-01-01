package software.ulpgc.chess.backend.domain;

import java.util.List;

public enum PieceType {
    KING(new SteppingPieceMovement(Displacement.ALL_AROUND)),
    QUEEN(new SlidingPieceMovement(Displacement.ALL_AROUND)),
    ROOK(new SlidingPieceMovement(Displacement.STRAIGHT_LINES)),
    BISHOP(new SlidingPieceMovement(Displacement.DIAGONALS)),
    KNIGHT(new SteppingPieceMovement(Displacement.KNIGHT_JUMPS)),
    PAWN(new PawnMovement());

    private final PieceMovement movement;

    PieceType(PieceMovement movement) {
        this.movement = movement;
    }

    List<Square> reachableSquares(Board board, Square origin, PieceColor color) {
        return movement.reachableSquares(board, origin, color);
    }
}
