package software.ulpgc.chess.backend.domain;

import java.util.Optional;

public record Move(Square origin, Square destination, Optional<PieceType> promotion) {
    public Move(Square origin, Square destination) {
        this(origin, destination, Optional.empty());
    }

    public static Move of(String origin, String destination) {
        return new Move(Square.of(origin), Square.of(destination));
    }

    public Move promotingTo(PieceType type) {
        return new Move(origin, destination, Optional.of(type));
    }
}
