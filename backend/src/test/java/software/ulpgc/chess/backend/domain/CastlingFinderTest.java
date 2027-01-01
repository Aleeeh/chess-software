package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static software.ulpgc.chess.backend.domain.PieceColor.BLACK;
import static software.ulpgc.chess.backend.domain.PieceColor.WHITE;
import static software.ulpgc.chess.backend.domain.PieceType.BISHOP;
import static software.ulpgc.chess.backend.domain.PieceType.KING;
import static software.ulpgc.chess.backend.domain.PieceType.KNIGHT;
import static software.ulpgc.chess.backend.domain.PieceType.ROOK;

class CastlingFinderTest {
    private static final Move KING_SIDE = Move.of("e1", "g1");
    private static final Move QUEEN_SIDE = Move.of("e1", "c1");

    private final CastlingFinder castlingFinder = new CastlingFinder(new CheckDetector());
    private final Board board = Board.empty()
            .withPiece(new Piece(WHITE, KING), Square.of("e1"))
            .withPiece(new Piece(WHITE, ROOK), Square.of("a1"))
            .withPiece(new Piece(WHITE, ROOK), Square.of("h1"));

    @Test
    void offersBothSides() {
        assertEquals(Set.of(KING_SIDE, QUEEN_SIDE), castlingMoves(board));
    }

    @Test
    void movesTheRookNextToTheKing() {
        Board boardAfterCastling = new GamePosition(board, WHITE).after(QUEEN_SIDE).board();

        assertEquals(Optional.of(new Piece(WHITE, KING)), boardAfterCastling.pieceAt(Square.of("c1")));
        assertEquals(Optional.of(new Piece(WHITE, ROOK)), boardAfterCastling.pieceAt(Square.of("d1")));
    }

    @Test
    void needsAFreePath() {
        assertEquals(Set.of(KING_SIDE),
                castlingMoves(board.withPiece(new Piece(WHITE, KNIGHT), Square.of("b1"))));
    }

    @Test
    void isNotAllowedInCheck() {
        assertEquals(Set.of(),
                castlingMoves(board.withPiece(new Piece(BLACK, ROOK), Square.of("e8"))));
    }

    @Test
    void isNotAllowedThroughAnAttackedSquare() {
        assertEquals(Set.of(QUEEN_SIDE),
                castlingMoves(board.withPiece(new Piece(BLACK, ROOK), Square.of("f8"))));
    }

    @Test
    void isNotAllowedIntoCheck() {
        Board boardWithAttackedDestination = board.withPiece(new Piece(BLACK, BISHOP), Square.of("d4"));

        List<Move> legalMoves = LegalMoveFinder.create()
                .legalMovesIn(new GamePosition(boardWithAttackedDestination, WHITE));

        assertFalse(legalMoves.contains(KING_SIDE));
    }

    @Test
    void isLostWhenTheRookHasMovedEvenIfItReturns() {
        GamePosition position = new GamePosition(board.withPiece(new Piece(BLACK, KING), Square.of("e8")), WHITE)
                .after(Move.of("h1", "h2")).after(Move.of("e8", "e7"))
                .after(Move.of("h2", "h1")).after(Move.of("e7", "e8"));

        assertEquals(List.of(QUEEN_SIDE), castlingFinder.movesIn(position));
    }

    private Set<Move> castlingMoves(Board board) {
        return Set.copyOf(castlingFinder.movesIn(new GamePosition(board, WHITE)));
    }
}
