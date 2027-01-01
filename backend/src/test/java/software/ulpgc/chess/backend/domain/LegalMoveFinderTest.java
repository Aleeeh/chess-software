package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static software.ulpgc.chess.backend.domain.PieceColor.BLACK;
import static software.ulpgc.chess.backend.domain.PieceColor.WHITE;
import static software.ulpgc.chess.backend.domain.PieceType.BISHOP;
import static software.ulpgc.chess.backend.domain.PieceType.KING;
import static software.ulpgc.chess.backend.domain.PieceType.PAWN;
import static software.ulpgc.chess.backend.domain.PieceType.ROOK;

class LegalMoveFinderTest {
    private final LegalMoveFinder legalMoveFinder = LegalMoveFinder.create();

    @Test
    void doesNotLetAPieceUncoverItsKing() {
        Board board = Board.empty()
                .withPiece(new Piece(WHITE, KING), Square.of("a1"))
                .withPiece(new Piece(WHITE, PAWN), Square.of("b2"))
                .withPiece(new Piece(BLACK, BISHOP), Square.of("h8"));

        Set<Move> moves = Set.copyOf(legalMoveFinder.legalMovesIn(new GamePosition(board, WHITE)));

        assertEquals(Set.of(Move.of("a1", "a2"), Move.of("a1", "b1")), moves);
    }

    @Test
    void onlyOffersMovesThatEndACheck() {
        Board board = Board.empty()
                .withPiece(new Piece(WHITE, KING), Square.of("a1"))
                .withPiece(new Piece(WHITE, PAWN), Square.of("g2"))
                .withPiece(new Piece(BLACK, ROOK), Square.of("a8"));

        Set<Move> moves = Set.copyOf(legalMoveFinder.legalMovesIn(new GamePosition(board, WHITE)));

        assertEquals(Set.of(Move.of("a1", "b1"), Move.of("a1", "b2")), moves);
    }
}
