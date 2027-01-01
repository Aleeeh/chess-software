package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static software.ulpgc.chess.backend.domain.PieceColor.WHITE;
import static software.ulpgc.chess.backend.domain.PieceType.BISHOP;
import static software.ulpgc.chess.backend.domain.PieceType.KNIGHT;
import static software.ulpgc.chess.backend.domain.PieceType.PAWN;
import static software.ulpgc.chess.backend.domain.PieceType.QUEEN;
import static software.ulpgc.chess.backend.domain.PieceType.ROOK;

class PromotionTest {
    private final Board board = Board.empty().withPiece(new Piece(WHITE, PAWN), Square.of("a7"));
    private final GamePosition position = new GamePosition(board, WHITE);
    private final Move advance = Move.of("a7", "a8");

    @Test
    void offersFourPiecesAndNeverAPawn() {
        List<Move> moves = LegalMoveFinder.create().legalMovesIn(position);

        assertEquals(Set.of(
                advance.promotingTo(QUEEN), advance.promotingTo(ROOK),
                advance.promotingTo(BISHOP), advance.promotingTo(KNIGHT)), Set.copyOf(moves));
    }

    @Test
    void replacesThePawnWithTheChosenPiece() {
        Board boardAfterPromotion = position.after(advance.promotingTo(KNIGHT)).board();

        assertEquals(Optional.of(new Piece(WHITE, KNIGHT)), boardAfterPromotion.pieceAt(Square.of("a8")));
    }
}
