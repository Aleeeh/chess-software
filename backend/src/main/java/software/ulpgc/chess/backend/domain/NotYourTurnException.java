package software.ulpgc.chess.backend.domain;

public class NotYourTurnException extends RuntimeException {
    public NotYourTurnException() {
        super("Es el turno del rival");
    }
}
