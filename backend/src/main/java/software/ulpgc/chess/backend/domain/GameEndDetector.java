package software.ulpgc.chess.backend.domain;

import java.util.Optional;

/** La partida termina cuando quien tiene el turno no puede mover: con jaque es mate y sin jaque es ahogado. */
public class GameEndDetector {
    private final LegalMoveFinder legalMoveFinder;
    private final CheckDetector checkDetector;

    public GameEndDetector(LegalMoveFinder legalMoveFinder, CheckDetector checkDetector) {
        this.legalMoveFinder = legalMoveFinder;
        this.checkDetector = checkDetector;
    }

    public Optional<GameEnd> findEndIn(GamePosition position) {
        if (!legalMoveFinder.legalMovesIn(position).isEmpty()) {
            return Optional.empty();
        }
        return checkDetector.isInCheck(position.board(), position.turn())
                ? Optional.of(GameEnd.CHECKMATE)
                : Optional.of(GameEnd.STALEMATE);
    }
}
