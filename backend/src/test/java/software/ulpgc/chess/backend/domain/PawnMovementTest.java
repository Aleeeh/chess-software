package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static software.ulpgc.chess.backend.domain.PieceColor.BLACK;
import static software.ulpgc.chess.backend.domain.PieceColor.WHITE;
import static software.ulpgc.chess.backend.domain.PieceType.KNIGHT;

class PawnMovementTest {
    private final PieceMovement pawnMovement = new PawnMovement();

    @Test
    void advancesOneOrTwoSquaresFromItsInitialRow() {
        assertEquals(SquareSet.of("e3", "e4"), squaresFrom("e2", Board.empty(), WHITE));
        assertEquals(SquareSet.of("e6", "e5"), squaresFrom("e7", Board.empty(), BLACK));
    }

    @Test
    void advancesOneSquareAfterLeavingItsInitialRow() {
        assertEquals(SquareSet.of("e4"), squaresFrom("e3", Board.empty(), WHITE));
        assertEquals(SquareSet.of("e5"), squaresFrom("e6", Board.empty(), BLACK));
    }

    @Test
    void cannotJumpOverAPiece() {
        Board board = Board.empty().withPiece(new Piece(BLACK, KNIGHT), Square.of("e3"));

        assertEquals(SquareSet.of(), squaresFrom("e2", board, WHITE));
    }

    @Test
    void cannotCaptureForwards() {
        Board board = Board.empty().withPiece(new Piece(BLACK, KNIGHT), Square.of("e4"));

        assertEquals(SquareSet.of("e3"), squaresFrom("e2", board, WHITE));
    }

    @Test
    void capturesRivalsInDiagonal() {
        Board board = Board.empty()
                .withPiece(new Piece(BLACK, KNIGHT), Square.of("d5"))
                .withPiece(new Piece(WHITE, KNIGHT), Square.of("f5"));

        assertEquals(SquareSet.of("d5", "e5"), squaresFrom("e4", board, WHITE));
    }

    @Test
    void hasNoSquaresAtTheEndOfTheBoard() {
        assertEquals(SquareSet.of(), squaresFrom("e8", Board.empty(), WHITE));
    }

    private Set<Square> squaresFrom(String origin, Board board, PieceColor color) {
        List<Square> squares = pawnMovement.reachableSquares(board, Square.of(origin), color);
        return SquareSet.of(squares);
    }
}
