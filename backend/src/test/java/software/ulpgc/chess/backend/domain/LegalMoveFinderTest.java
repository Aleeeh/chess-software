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
    private final LegalMoveFinder legalMoveFinder = new LegalMoveFinder(new CheckDetector());

    @Test
    void findsTheKnownNumberOfMoveSequencesFromTheBeginning() {
        assertEquals(20, countSequences(GamePosition.initial(), 1));
        assertEquals(400, countSequences(GamePosition.initial(), 2));
        assertEquals(8902, countSequences(GamePosition.initial(), 3));
    }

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

    private long countSequences(GamePosition position, int length) {
        if (length == 0) {
            return 1;
        }
        return legalMoveFinder.legalMovesIn(position).stream()
                .mapToLong(move -> countSequences(position.after(move), length - 1))
                .sum();
    }
}
