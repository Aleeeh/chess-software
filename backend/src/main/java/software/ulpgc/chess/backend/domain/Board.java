package software.ulpgc.chess.backend.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

/** Tablero inmutable: cada cambio devuelve un tablero nuevo y deja este como estaba. */
public class Board {
    private final Map<Square, Piece> pieces;

    private Board(Map<Square, Piece> pieces) {
        this.pieces = Map.copyOf(pieces);
    }

    public static Board empty() {
        return new Board(Map.of());
    }

    public static Board initial() {
        return new Board(InitialPlacement.create());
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

    public boolean hasPieceOfType(PieceType type, Square square) {
        return pieceAt(square).filter(piece -> piece.type() == type).isPresent();
    }

    public List<Square> squaresOf(PieceColor color) {
        return squaresWith(piece -> piece.color() == color);
    }

    public List<Square> squaresOf(Piece wantedPiece) {
        return squaresWith(wantedPiece::equals);
    }

    private List<Square> squaresWith(Predicate<Piece> condition) {
        return pieces.keySet().stream()
                .filter(square -> condition.test(pieces.get(square)))
                .toList();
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

    public Board withoutPiece(Square square) {
        Map<Square, Piece> newPieces = new HashMap<>(pieces);
        newPieces.remove(square);
        return new Board(newPieces);
    }

    public Board withMove(Move move) {
        Map<Square, Piece> newPieces = new HashMap<>(pieces);
        newPieces.put(move.destination(), newPieces.remove(move.origin()));
        return new Board(newPieces);
    }
}
