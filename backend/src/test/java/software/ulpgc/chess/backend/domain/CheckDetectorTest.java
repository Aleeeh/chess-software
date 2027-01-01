package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static software.ulpgc.chess.backend.domain.PieceColor.BLACK;
import static software.ulpgc.chess.backend.domain.PieceColor.WHITE;
import static software.ulpgc.chess.backend.domain.PieceType.KING;
import static software.ulpgc.chess.backend.domain.PieceType.PAWN;
import static software.ulpgc.chess.backend.domain.PieceType.ROOK;

class CheckDetectorTest {
    private final CheckDetector checkDetector = new CheckDetector();
    private final Board boardWithKing = Board.empty().withPiece(new Piece(WHITE, KING), Square.of("e1"));

    @Test
    void findsNoCheckAtTheBeginning() {
        assertFalse(checkDetector.isInCheck(Board.initial(), WHITE));
        assertFalse(checkDetector.isInCheck(Board.initial(), BLACK));
    }

    @Test
    void detectsARivalThatReachesTheKing() {
        Board board = boardWithKing.withPiece(new Piece(BLACK, ROOK), Square.of("e8"));

        assertTrue(checkDetector.isInCheck(board, WHITE));
    }

    @Test
    void findsNoCheckWhenAnotherPieceIsInBetween() {
        Board board = boardWithKing
                .withPiece(new Piece(BLACK, ROOK), Square.of("e8"))
                .withPiece(new Piece(WHITE, PAWN), Square.of("e2"));

        assertFalse(checkDetector.isInCheck(board, WHITE));
    }

    @Test
    void detectsAPawnOnlyInDiagonal() {
        assertTrue(checkDetector.isInCheck(
                boardWithKing.withPiece(new Piece(BLACK, PAWN), Square.of("d2")), WHITE));
        assertFalse(checkDetector.isInCheck(
                boardWithKing.withPiece(new Piece(BLACK, PAWN), Square.of("e2")), WHITE));
    }
}
