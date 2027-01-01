package software.ulpgc.chess.backend.domain;

import java.util.List;

public record Displacement(int columns, int rows) {
    public static final List<Displacement> STRAIGHT_LINES = List.of(
            new Displacement(0, 1), new Displacement(1, 0),
            new Displacement(0, -1), new Displacement(-1, 0));

    public static final List<Displacement> DIAGONALS = List.of(
            new Displacement(1, 1), new Displacement(1, -1),
            new Displacement(-1, -1), new Displacement(-1, 1));

    public static final List<Displacement> ALL_AROUND = List.of(
            new Displacement(0, 1), new Displacement(1, 1),
            new Displacement(1, 0), new Displacement(1, -1),
            new Displacement(0, -1), new Displacement(-1, -1),
            new Displacement(-1, 0), new Displacement(-1, 1));

    public static final List<Displacement> KNIGHT_JUMPS = List.of(
            new Displacement(1, 2), new Displacement(2, 1),
            new Displacement(2, -1), new Displacement(1, -2),
            new Displacement(-1, -2), new Displacement(-2, -1),
            new Displacement(-2, 1), new Displacement(-1, 2));
}
