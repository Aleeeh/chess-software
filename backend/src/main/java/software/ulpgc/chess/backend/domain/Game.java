package software.ulpgc.chess.backend.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Partida en juego: solo acepta jugadas legales de quien tiene el turno. */
public class Game {
    private final LegalMoveFinder legalMoveFinder;
    private final GameEndDetector gameEndDetector;
    private final List<Move> moves = new ArrayList<>();
    private GamePosition position = GamePosition.initial();

    private Game(LegalMoveFinder legalMoveFinder, GameEndDetector gameEndDetector) {
        this.legalMoveFinder = legalMoveFinder;
        this.gameEndDetector = gameEndDetector;
    }

    public static Game start() {
        CheckDetector checkDetector = new CheckDetector();
        LegalMoveFinder legalMoveFinder = new LegalMoveFinder(checkDetector);
        return new Game(legalMoveFinder, new GameEndDetector(legalMoveFinder, checkDetector));
    }

    public void play(PieceColor player, Move move) {
        requireActive();
        requireTurnOf(player);
        requireLegal(move);
        moves.add(move);
        position = position.after(move);
    }

    public Optional<GameEnd> end() {
        return gameEndDetector.findEndIn(position);
    }

    public GamePosition position() {
        return position;
    }

    public List<Move> moves() {
        return List.copyOf(moves);
    }

    private void requireActive() {
        if (end().isPresent()) {
            throw new GameNotActiveException();
        }
    }

    private void requireTurnOf(PieceColor player) {
        if (player != position.turn()) {
            throw new NotYourTurnException();
        }
    }

    private void requireLegal(Move move) {
        if (!legalMoveFinder.legalMovesIn(position).contains(move)) {
            throw new IllegalMoveException(move);
        }
    }
}
