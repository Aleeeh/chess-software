package software.ulpgc.chess.backend.domain;

import java.util.List;
import java.util.Optional;

/** Rey y caballo: dan un único paso o salto, sin importar qué haya en medio. */
public class SteppingPieceMovement implements PieceMovement {
    private final List<Displacement> steps;

    public SteppingPieceMovement(List<Displacement> steps) {
        this.steps = steps;
    }

    @Override
    public List<Square> reachableSquares(Board board, Square origin, PieceColor color) {
        return steps.stream()
                .map(origin::movedBy)
                .flatMap(Optional::stream)
                .filter(square -> board.isEmpty(square) || board.hasRivalOf(color, square))
                .toList();
    }
}
