package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static software.ulpgc.chess.backend.domain.PieceColor.BLACK;
import static software.ulpgc.chess.backend.domain.PieceColor.WHITE;
import static software.ulpgc.chess.backend.domain.PieceType.PAWN;

class SlidingPieceMovementTest {
    private static final Square D4 = Square.of("d4");

    @Test
    void rookMovesInStraightLines() {
        List<Square> squares = new SlidingPieceMovement(Displacement.STRAIGHT_LINES)
                .reachableSquares(Board.empty(), D4, WHITE);

        assertEquals(SquareSet.of(
                "d1", "d2", "d3", "d5", "d6", "d7", "d8",
                "a4", "b4", "c4", "e4", "f4", "g4", "h4"), SquareSet.of(squares));
    }

    @Test
    void bishopMovesInDiagonals() {
        List<Square> squares = new SlidingPieceMovement(Displacement.DIAGONALS)
                .reachableSquares(Board.empty(), D4, WHITE);

        assertEquals(SquareSet.of(
                "a1", "b2", "c3", "e5", "f6", "g7", "h8",
                "a7", "b6", "c5", "e3", "f2", "g1"), SquareSet.of(squares));
    }

    @Test
    void queenMovesInEveryDirection() {
        List<Square> squares = new SlidingPieceMovement(Displacement.ALL_AROUND)
                .reachableSquares(Board.empty(), D4, WHITE);

        assertEquals(27, squares.size());
    }

    @Test
    void stopsBeforeOwnPiecesAndCapturesRivals() {
        Board board = Board.empty()
                .withPiece(new Piece(WHITE, PAWN), Square.of("d6"))
                .withPiece(new Piece(BLACK, PAWN), Square.of("f4"));

        List<Square> squares = new SlidingPieceMovement(Displacement.STRAIGHT_LINES)
                .reachableSquares(board, D4, WHITE);

        assertEquals(SquareSet.of(
                "d1", "d2", "d3", "d5",
                "a4", "b4", "c4", "e4", "f4"), SquareSet.of(squares));
    }
}
