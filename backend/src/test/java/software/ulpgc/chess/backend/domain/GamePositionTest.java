package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GamePositionTest {
    @Test
    void whiteMovesFirst() {
        assertEquals(PieceColor.WHITE, GamePosition.initial().turn());
    }

    @Test
    void passesTheTurnAfterAMove() {
        GamePosition position = GamePosition.initial().after(Move.of("e2", "e4"));

        assertEquals(PieceColor.BLACK, position.turn());
        assertTrue(position.board().isEmpty(Square.of("e2")));
    }

    @Test
    void remembersTheLastMove() {
        assertEquals(Optional.empty(), GamePosition.initial().lastMove());
        assertEquals(Optional.of(Move.of("e2", "e4")),
                GamePosition.initial().after(Move.of("e2", "e4")).lastMove());
    }
}
