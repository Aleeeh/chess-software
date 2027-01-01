package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static software.ulpgc.chess.backend.domain.PieceColor.BLACK;
import static software.ulpgc.chess.backend.domain.PieceColor.WHITE;
import static software.ulpgc.chess.backend.domain.PieceType.PAWN;

class SteppingPieceMovementTest {
    private final PieceMovement kingMovement = new SteppingPieceMovement(Displacement.ALL_AROUND);
    private final PieceMovement knightMovement = new SteppingPieceMovement(Displacement.KNIGHT_JUMPS);

    @Test
    void kingMovesOneSquareInEveryDirection() {
        List<Square> squares = kingMovement.reachableSquares(Board.empty(), Square.of("d4"), WHITE);

        assertEquals(SquareSet.of("c3", "c4", "c5", "d3", "d5", "e3", "e4", "e5"), SquareSet.of(squares));
    }

    @Test
    void knightStaysInsideTheBoard() {
        List<Square> squares = knightMovement.reachableSquares(Board.empty(), Square.of("a1"), WHITE);

        assertEquals(SquareSet.of("b3", "c2"), SquareSet.of(squares));
    }

    @Test
    void knightJumpsOverOtherPieces() {
        List<Square> squares = knightMovement.reachableSquares(Board.initial(), Square.of("b1"), WHITE);

        assertEquals(SquareSet.of("a3", "c3"), SquareSet.of(squares));
    }

    @Test
    void capturesRivalsButNotOwnPieces() {
        Board board = Board.empty()
                .withPiece(new Piece(WHITE, PAWN), Square.of("b3"))
                .withPiece(new Piece(BLACK, PAWN), Square.of("c2"));

        List<Square> squares = knightMovement.reachableSquares(board, Square.of("a1"), WHITE);

        assertEquals(SquareSet.of("c2"), SquareSet.of(squares));
    }
}
