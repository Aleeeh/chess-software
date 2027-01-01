package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static software.ulpgc.chess.backend.domain.PieceColor.BLACK;
import static software.ulpgc.chess.backend.domain.PieceColor.WHITE;
import static software.ulpgc.chess.backend.domain.PieceType.KING;
import static software.ulpgc.chess.backend.domain.PieceType.QUEEN;
import static software.ulpgc.chess.backend.domain.PieceType.ROOK;

class GameEndDetectorTest {
    private final CheckDetector checkDetector = new CheckDetector();
    private final GameEndDetector gameEndDetector =
            new GameEndDetector(new LegalMoveFinder(checkDetector), checkDetector);
    private final Board boardWithBlackKing = Board.empty().withPiece(new Piece(BLACK, KING), Square.of("h8"));

    @Test
    void doesNotEndAtTheBeginning() {
        assertEquals(Optional.empty(), gameEndDetector.findEndIn(GamePosition.initial()));
    }

    @Test
    void detectsCheckmate() {
        Board board = boardWithBlackKing
                .withPiece(new Piece(WHITE, ROOK), Square.of("a8"))
                .withPiece(new Piece(WHITE, ROOK), Square.of("b7"));

        assertEquals(Optional.of(GameEnd.CHECKMATE), gameEndDetector.findEndIn(new GamePosition(board, BLACK)));
    }

    @Test
    void detectsStalemate() {
        Board board = boardWithBlackKing.withPiece(new Piece(WHITE, QUEEN), Square.of("g6"));

        assertEquals(Optional.of(GameEnd.STALEMATE), gameEndDetector.findEndIn(new GamePosition(board, BLACK)));
    }

    @Test
    void doesNotEndWhenTheCheckCanBeAvoided() {
        Board board = boardWithBlackKing.withPiece(new Piece(WHITE, ROOK), Square.of("a8"));

        assertEquals(Optional.empty(), gameEndDetector.findEndIn(new GamePosition(board, BLACK)));
    }
}
