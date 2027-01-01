package software.ulpgc.chess.backend.domain;

import java.util.List;
import java.util.stream.Stream;

import static software.ulpgc.chess.backend.domain.PieceType.BISHOP;
import static software.ulpgc.chess.backend.domain.PieceType.KNIGHT;
import static software.ulpgc.chess.backend.domain.PieceType.PAWN;
import static software.ulpgc.chess.backend.domain.PieceType.QUEEN;
import static software.ulpgc.chess.backend.domain.PieceType.ROOK;

/** Un peón que llega a la última fila se cambia obligatoriamente por otra pieza. */
class PromotionRule {
    private static final List<PieceType> PROMOTION_TYPES = List.of(QUEEN, ROOK, BISHOP, KNIGHT);
    private static final int FIRST_ROW = 0;
    private static final int LAST_ROW = 7;

    Stream<Move> applyTo(Move move, PieceType type) {
        return type == PAWN && isAtTheEdge(move.destination())
                ? PROMOTION_TYPES.stream().map(move::promotingTo)
                : Stream.of(move);
    }

    private boolean isAtTheEdge(Square square) {
        return square.row() == FIRST_ROW || square.row() == LAST_ROW;
    }
}
