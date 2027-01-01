package software.ulpgc.chess.backend.domain;

public class GameNotActiveException extends RuntimeException {
    public GameNotActiveException() {
        super("La partida ya ha terminado");
    }
}
