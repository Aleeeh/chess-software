package software.ulpgc.chess.backend.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static software.ulpgc.chess.backend.domain.PieceColor.BLACK;
import static software.ulpgc.chess.backend.domain.PieceColor.WHITE;
import static software.ulpgc.chess.backend.domain.PieceType.BISHOP;
import static software.ulpgc.chess.backend.domain.PieceType.KING;
import static software.ulpgc.chess.backend.domain.PieceType.KNIGHT;
import static software.ulpgc.chess.backend.domain.PieceType.PAWN;
import static software.ulpgc.chess.backend.domain.PieceType.QUEEN;
import static software.ulpgc.chess.backend.domain.PieceType.ROOK;

/** Tablero inmutable: cada cambio devuelve un tablero nuevo y deja este como estaba. */
public class Board {
    private static final List<PieceType> BACK_ROW =
            List.of(ROOK, KNIGHT, BISHOP, QUEEN, KING, BISHOP, KNIGHT, ROOK);

    private final Map<Square, Piece> pieces;

    private Board(Map<Square, Piece> pieces) {
        this.pieces = Map.copyOf(pieces);
    }

    public static Board empty() {
        return new Board(Map.of());
    }

    public static Board initial() {
        Map<Square, Piece> pieces = new HashMap<>();
        for (int column = 0; column < BACK_ROW.size(); column++) {
            pieces.put(new Square(column, 0), new Piece(WHITE, BACK_ROW.get(column)));
            pieces.put(new Square(column, 1), new Piece(WHITE, PAWN));
            pieces.put(new Square(column, 6), new Piece(BLACK, PAWN));
            pieces.put(new Square(column, 7), new Piece(BLACK, BACK_ROW.get(column)));
        }
        return new Board(pieces);
    }

    public Optional<Piece> pieceAt(Square square) {
        return Optional.ofNullable(pieces.get(square));
    }

    public boolean isEmpty(Square square) {
        return !pieces.containsKey(square);
    }

    public boolean hasRivalOf(PieceColor color, Square square) {
        return pieceAt(square).filter(piece -> piece.color() != color).isPresent();
    }

    public List<Square> reachableSquaresFrom(Square origin) {
        return pieceAt(origin)
                .map(piece -> piece.reachableSquares(this, origin))
                .orElse(List.of());
    }

    public Board withPiece(Piece piece, Square square) {
        Map<Square, Piece> newPieces = new HashMap<>(pieces);
        newPieces.put(square, piece);
        return new Board(newPieces);
    }
}
