package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static software.ulpgc.chess.backend.domain.PieceColor.BLACK;
import static software.ulpgc.chess.backend.domain.PieceColor.WHITE;
import static software.ulpgc.chess.backend.domain.PieceType.KING;
import static software.ulpgc.chess.backend.domain.PieceType.PAWN;
import static software.ulpgc.chess.backend.domain.PieceType.QUEEN;

class BoardTest {
    @Test
    void placesPiecesInTheirInitialSquares() {
        Board board = Board.initial();

        assertEquals(Optional.of(new Piece(WHITE, KING)), board.pieceAt(Square.of("e1")));
        assertEquals(Optional.of(new Piece(BLACK, QUEEN)), board.pieceAt(Square.of("d8")));
        assertEquals(Optional.of(new Piece(BLACK, PAWN)), board.pieceAt(Square.of("a7")));
        assertTrue(board.isEmpty(Square.of("e4")));
    }

    @Test
    void doesNotChangeWhenAPieceIsAdded() {
        Board board = Board.empty();

        Board boardWithKing = board.withPiece(new Piece(WHITE, KING), Square.of("e1"));

        assertTrue(board.isEmpty(Square.of("e1")));
        assertFalse(boardWithKing.isEmpty(Square.of("e1")));
    }

    @Test
    void distinguishesRivalsFromOwnPieces() {
        Board board = Board.initial();

        assertTrue(board.hasRivalOf(WHITE, Square.of("e7")));
        assertFalse(board.hasRivalOf(WHITE, Square.of("e2")));
        assertFalse(board.hasRivalOf(WHITE, Square.of("e4")));
    }

    @Test
    void movesEachPieceAccordingToItsType() {
        Board board = Board.initial();

        assertEquals(SquareSet.of("e3", "e4"), SquareSet.of(board.reachableSquaresFrom(Square.of("e2"))));
        assertEquals(SquareSet.of("f6", "h6"), SquareSet.of(board.reachableSquaresFrom(Square.of("g8"))));
        assertEquals(SquareSet.of(), SquareSet.of(board.reachableSquaresFrom(Square.of("a1"))));
    }

    @Test
    void hasNoReachableSquaresFromAnEmptySquare() {
        assertEquals(SquareSet.of(), SquareSet.of(Board.initial().reachableSquaresFrom(Square.of("e4"))));
    }

    @Test
    void replacesTheCapturedPieceWhenMoving() {
        Board board = Board.empty()
                .withPiece(new Piece(WHITE, QUEEN), Square.of("d1"))
                .withPiece(new Piece(BLACK, PAWN), Square.of("d7"));

        Board boardAfterCapture = board.withMove(Move.of("d1", "d7"));

        assertTrue(boardAfterCapture.isEmpty(Square.of("d1")));
        assertEquals(Optional.of(new Piece(WHITE, QUEEN)), boardAfterCapture.pieceAt(Square.of("d7")));
    }
}
