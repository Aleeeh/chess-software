package software.ulpgc.chess.backend.domain;

import java.util.List;
import java.util.stream.Stream;

/** Busca las jugadas de quien tiene el turno y descarta las que dejan a su rey en jaque. */
public class LegalMoveFinder {
    private final CheckDetector checkDetector;

    public LegalMoveFinder(CheckDetector checkDetector) {
        this.checkDetector = checkDetector;
    }

    public List<Move> legalMovesIn(GamePosition position) {
        return position.board().squaresOf(position.turn()).stream()
                .flatMap(origin -> movesFrom(origin, position.board()))
                .filter(move -> keepsKingSafe(move, position))
                .toList();
    }

    private Stream<Move> movesFrom(Square origin, Board board) {
        return board.reachableSquaresFrom(origin).stream()
                .map(destination -> new Move(origin, destination));
    }

    private boolean keepsKingSafe(Move move, GamePosition position) {
        return !checkDetector.isInCheck(position.board().withMove(move), position.turn());
    }
}
