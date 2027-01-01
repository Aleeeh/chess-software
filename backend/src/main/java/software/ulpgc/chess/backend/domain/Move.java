package software.ulpgc.chess.backend.domain;

public record Move(Square origin, Square destination) {
    public static Move of(String origin, String destination) {
        return new Move(Square.of(origin), Square.of(destination));
    }
}
