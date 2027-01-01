package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static software.ulpgc.chess.backend.domain.PieceColor.BLACK;
import static software.ulpgc.chess.backend.domain.PieceColor.WHITE;

class GameTest {
    private final Game game = Game.start();

    @Test
    void recordsTheMovesInOrder() {
        game.play(WHITE, Move.of("e2", "e4"));
        game.play(BLACK, Move.of("e7", "e5"));

        assertEquals(List.of(Move.of("e2", "e4"), Move.of("e7", "e5")), game.moves());
        assertEquals(WHITE, game.position().turn());
    }

    @Test
    void rejectsAMoveOutOfTurn() {
        assertThrows(NotYourTurnException.class, () -> game.play(BLACK, Move.of("e7", "e5")));
    }

    @Test
    void doesNotChangeAfterAnIllegalMove() {
        assertThrows(IllegalMoveException.class, () -> game.play(WHITE, Move.of("e2", "e5")));

        assertEquals(List.of(), game.moves());
        assertEquals(WHITE, game.position().turn());
    }

    @Test
    void rejectsMovingARivalPiece() {
        assertThrows(IllegalMoveException.class, () -> game.play(WHITE, Move.of("e7", "e5")));
    }

    @Test
    void endsWithTheFastestCheckmate() {
        playFastestCheckmate();

        assertEquals(Optional.of(GameEnd.CHECKMATE), game.end());
        assertThrows(GameNotActiveException.class, () -> game.play(WHITE, Move.of("a2", "a3")));
    }

    private void playFastestCheckmate() {
        game.play(WHITE, Move.of("f2", "f3"));
        game.play(BLACK, Move.of("e7", "e5"));
        game.play(WHITE, Move.of("g2", "g4"));
        game.play(BLACK, Move.of("d8", "h4"));
    }
}
