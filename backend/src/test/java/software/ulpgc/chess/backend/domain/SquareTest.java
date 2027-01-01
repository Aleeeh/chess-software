package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SquareTest {
    @Test
    void readsColumnAndRowFromName() {
        assertEquals(new Square(4, 3), Square.of("e4"));
    }

    @Test
    void writesItsName() {
        assertEquals("h8", new Square(7, 7).name());
    }

    @Test
    void rejectsNamesOutsideTheBoard() {
        assertThrows(IllegalArgumentException.class, () -> Square.of("i9"));
    }

    @Test
    void movesInsideTheBoard() {
        assertEquals(Optional.of(Square.of("f6")), Square.of("e4").movedBy(new Displacement(1, 2)));
    }

    @Test
    void findsNoSquareWhenLeavingTheBoard() {
        assertEquals(Optional.empty(), Square.of("a1").movedBy(new Displacement(-1, 0)));
    }
}
