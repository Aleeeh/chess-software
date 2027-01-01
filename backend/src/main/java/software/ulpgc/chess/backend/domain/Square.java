package software.ulpgc.chess.backend.domain;

import java.util.Optional;

/** Casilla del tablero. La columna 0 es la "a" y la fila 0 es la "1". */
public record Square(int column, int row) {
    private static final int BOARD_SIZE = 8;

    public Square {
        if (!isInsideBoard(column, row)) {
            throw new IllegalArgumentException("Casilla fuera del tablero: columna " + column + ", fila " + row);
        }
    }

    public static Square of(String name) {
        if (!name.matches("[a-h][1-8]")) {
            throw new IllegalArgumentException("Nombre de casilla no válido: " + name);
        }
        return new Square(name.charAt(0) - 'a', name.charAt(1) - '1');
    }

    public String name() {
        return "" + (char) ('a' + column) + (row + 1);
    }

    public Optional<Square> movedBy(Displacement displacement) {
        int newColumn = column + displacement.columns();
        int newRow = row + displacement.rows();
        return isInsideBoard(newColumn, newRow)
                ? Optional.of(new Square(newColumn, newRow))
                : Optional.empty();
    }

    private static boolean isInsideBoard(int column, int row) {
        return column >= 0 && column < BOARD_SIZE && row >= 0 && row < BOARD_SIZE;
    }
}
