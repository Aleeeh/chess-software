package software.ulpgc.chess.backend.domain;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/** Enroque corto y largo: de qué columna a qué columna van el rey y la torre. */
enum CastlingSide {
    KING_SIDE(7, 6, 5),
    QUEEN_SIDE(0, 2, 3);

    private static final int KING_COLUMN = 4;

    private final int rookColumn;
    private final int kingDestinationColumn;
    private final int rookDestinationColumn;

    CastlingSide(int rookColumn, int kingDestinationColumn, int rookDestinationColumn) {
        this.rookColumn = rookColumn;
        this.kingDestinationColumn = kingDestinationColumn;
        this.rookDestinationColumn = rookDestinationColumn;
    }

    static Optional<CastlingSide> ofKingMove(Move move) {
        return Stream.of(values())
                .filter(side -> side.kingMove(move.origin().row()).equals(move))
                .findFirst();
    }

    Move kingMove(int row) {
        return new Move(new Square(KING_COLUMN, row), new Square(kingDestinationColumn, row));
    }

    Move rookMove(int row) {
        return new Move(new Square(rookColumn, row), new Square(rookDestinationColumn, row));
    }

    List<Square> squaresBetweenKingAndRook(int row) {
        int firstColumn = Math.min(KING_COLUMN, rookColumn) + 1;
        int lastColumn = Math.max(KING_COLUMN, rookColumn);
        return IntStream.range(firstColumn, lastColumn)
                .mapToObj(column -> new Square(column, row))
                .toList();
    }
}
