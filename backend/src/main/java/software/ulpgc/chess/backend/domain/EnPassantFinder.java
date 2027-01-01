package software.ulpgc.chess.backend.domain;

import java.util.List;
import java.util.Optional;

/** Captura al paso: un peón captura al peón rival que acaba de avanzar dos casillas y ha quedado a su lado. */
public class EnPassantFinder implements MoveFinder {
    private static final List<Displacement> SIDES = List.of(new Displacement(-1, 0), new Displacement(1, 0));

    @Override
    public List<Move> movesIn(GamePosition position) {
        return position.lastMove()
                .filter(lastMove -> isDoubleAdvance(lastMove, position.board()))
                .map(lastMove -> capturesOf(lastMove, position))
                .orElse(List.of());
    }

    private boolean isDoubleAdvance(Move move, Board board) {
        return board.hasPieceOfType(PieceType.PAWN, move.destination())
                && Math.abs(move.destination().row() - move.origin().row()) == 2;
    }

    private List<Move> capturesOf(Move doubleAdvance, GamePosition position) {
        Piece ownPawn = new Piece(position.turn(), PieceType.PAWN);
        return SIDES.stream()
                .map(side -> doubleAdvance.destination().movedBy(side))
                .flatMap(Optional::stream)
                .filter(square -> position.board().pieceAt(square).equals(Optional.of(ownPawn)))
                .map(square -> new Move(square, skippedSquare(doubleAdvance)))
                .toList();
    }

    private Square skippedSquare(Move doubleAdvance) {
        int middleRow = (doubleAdvance.origin().row() + doubleAdvance.destination().row()) / 2;
        return new Square(doubleAdvance.origin().column(), middleRow);
    }
}
