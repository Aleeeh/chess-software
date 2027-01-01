package software.ulpgc.chess.backend.domain;

import java.util.List;

/** Reúne todas las jugadas de quien tiene el turno y descarta las que dejan a su rey en jaque. */
public class LegalMoveFinder {
    private final List<MoveFinder> moveFinders;
    private final CheckDetector checkDetector;

    public LegalMoveFinder(List<MoveFinder> moveFinders, CheckDetector checkDetector) {
        this.moveFinders = moveFinders;
        this.checkDetector = checkDetector;
    }

    public static LegalMoveFinder create() {
        CheckDetector checkDetector = new CheckDetector();
        List<MoveFinder> moveFinders =
                List.of(new OrdinaryMoveFinder(), new EnPassantFinder(), new CastlingFinder(checkDetector));
        return new LegalMoveFinder(moveFinders, checkDetector);
    }

    public List<Move> legalMovesIn(GamePosition position) {
        return moveFinders.stream()
                .flatMap(moveFinder -> moveFinder.movesIn(position).stream())
                .filter(move -> keepsKingSafe(move, position))
                .toList();
    }

    private boolean keepsKingSafe(Move move, GamePosition position) {
        return !checkDetector.isInCheck(position.after(move).board(), position.turn());
    }
}
