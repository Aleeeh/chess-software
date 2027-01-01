package software.ulpgc.chess.backend.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static software.ulpgc.chess.backend.domain.PieceColor.BLACK;
import static software.ulpgc.chess.backend.domain.PieceColor.WHITE;
import static software.ulpgc.chess.backend.domain.PieceType.BISHOP;
import static software.ulpgc.chess.backend.domain.PieceType.KING;
import static software.ulpgc.chess.backend.domain.PieceType.KNIGHT;
import static software.ulpgc.chess.backend.domain.PieceType.PAWN;
import static software.ulpgc.chess.backend.domain.PieceType.QUEEN;
import static software.ulpgc.chess.backend.domain.PieceType.ROOK;

/** Casillas que ocupan las piezas al empezar una partida. */
class InitialPlacement {
    private static final List<PieceType> BACK_ROW =
            List.of(ROOK, KNIGHT, BISHOP, QUEEN, KING, BISHOP, KNIGHT, ROOK);

    static Map<Square, Piece> create() {
        Map<Square, Piece> pieces = new HashMap<>();
        for (int column = 0; column < BACK_ROW.size(); column++) {
            pieces.put(new Square(column, 0), new Piece(WHITE, BACK_ROW.get(column)));
            pieces.put(new Square(column, 1), new Piece(WHITE, PAWN));
            pieces.put(new Square(column, 6), new Piece(BLACK, PAWN));
            pieces.put(new Square(column, 7), new Piece(BLACK, BACK_ROW.get(column)));
        }
        return pieces;
    }
}
