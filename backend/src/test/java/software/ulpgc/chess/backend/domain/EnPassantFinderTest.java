package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static software.ulpgc.chess.backend.domain.PieceColor.WHITE;
import static software.ulpgc.chess.backend.domain.PieceType.PAWN;

class EnPassantFinderTest {
    private final EnPassantFinder enPassantFinder = new EnPassantFinder();
    private final GamePosition positionWithAdvancedPawn = GamePosition.initial()
            .after(Move.of("e2", "e4")).after(Move.of("a7", "a6"))
            .after(Move.of("e4", "e5"));

    @Test
    void capturesAPawnThatHasJustAdvancedTwoSquares() {
        GamePosition position = positionWithAdvancedPawn.after(Move.of("d7", "d5"));

        assertEquals(List.of(Move.of("e5", "d6")), enPassantFinder.movesIn(position));
    }

    @Test
    void removesTheCapturedPawn() {
        Board board = positionWithAdvancedPawn
                .after(Move.of("d7", "d5"))
                .after(Move.of("e5", "d6")).board();

        assertTrue(board.isEmpty(Square.of("d5")));
        assertEquals(Optional.of(new Piece(WHITE, PAWN)), board.pieceAt(Square.of("d6")));
    }

    @Test
    void isOnlyPossibleInTheNextMove() {
        GamePosition position = positionWithAdvancedPawn
                .after(Move.of("d7", "d5"))
                .after(Move.of("h2", "h3")).after(Move.of("h7", "h6"));

        assertEquals(List.of(), enPassantFinder.movesIn(position));
    }

    @Test
    void ignoresPawnsThatAdvanceOneSquare() {
        GamePosition position = positionWithAdvancedPawn.after(Move.of("d7", "d6"));

        assertEquals(List.of(), enPassantFinder.movesIn(position));
    }
}
