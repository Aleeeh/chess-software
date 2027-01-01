package software.ulpgc.chess.backend.domain;

public class IllegalMoveException extends RuntimeException {
    public IllegalMoveException(Move move) {
        super("Jugada no permitida: de " + move.origin().name() + " a " + move.destination().name());
    }
}
