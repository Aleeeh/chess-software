package software.ulpgc.chess.backend.domain;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

/** Enroque: el rey y una torre que no se han movido se cruzan, sin piezas en medio ni jaque en el camino. */
public class CastlingFinder implements MoveFinder {
    private static final int WHITE_ROW = 0;
    private static final int BLACK_ROW = 7;

    private final CheckDetector checkDetector;

    public CastlingFinder(CheckDetector checkDetector) {
        this.checkDetector = checkDetector;
    }

    @Override
    public List<Move> movesIn(GamePosition position) {
        int row = position.turn() == PieceColor.WHITE ? WHITE_ROW : BLACK_ROW;
        return Stream.of(CastlingSide.values())
                .filter(side -> hasKingAndRookInPlace(side, row, position))
                .filter(side -> hasFreePath(side, row, position.board()))
                .filter(side -> hasSafePath(side, row, position))
                .map(side -> side.kingMove(row))
                .toList();
    }

    private boolean hasKingAndRookInPlace(CastlingSide side, int row, GamePosition position) {
        return isUnmoved(PieceType.KING, side.kingMove(row).origin(), position)
                && isUnmoved(PieceType.ROOK, side.rookMove(row).origin(), position);
    }

    private boolean isUnmoved(PieceType type, Square square, GamePosition position) {
        Piece ownPiece = new Piece(position.turn(), type);
        return position.board().pieceAt(square).equals(Optional.of(ownPiece))
                && position.isUntouched(square);
    }

    private boolean hasFreePath(CastlingSide side, int row, Board board) {
        return side.squaresBetweenKingAndRook(row).stream().allMatch(board::isEmpty);
    }

    private boolean hasSafePath(CastlingSide side, int row, GamePosition position) {
        Square kingSquare = side.kingMove(row).origin();
        Move firstStep = new Move(kingSquare, side.rookMove(row).destination());
        return !checkDetector.isInCheck(position.board(), position.turn())
                && !checkDetector.isInCheck(position.board().withMove(firstStep), position.turn());
    }
}
