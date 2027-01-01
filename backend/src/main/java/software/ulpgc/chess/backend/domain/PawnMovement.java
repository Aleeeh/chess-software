package software.ulpgc.chess.backend.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

/** Peón: avanza recto si la casilla está libre y captura en diagonal. */
public class PawnMovement implements PieceMovement {
    private static final int WHITE_INITIAL_ROW = 1;
    private static final int BLACK_INITIAL_ROW = 6;

    @Override
    public List<Square> reachableSquares(Board board, Square origin, PieceColor color) {
        List<Square> squares = new ArrayList<>(advances(board, origin, color));
        squares.addAll(captures(board, origin, color));
        return squares;
    }

    private List<Square> advances(Board board, Square origin, PieceColor color) {
        List<Square> squares = new ArrayList<>();
        Displacement forward = new Displacement(0, forwardRows(color));
        int maximumSteps = isInInitialRow(origin, color) ? 2 : 1;
        Optional<Square> next = origin.movedBy(forward);
        while (squares.size() < maximumSteps && next.isPresent() && board.isEmpty(next.get())) {
            squares.add(next.get());
            next = next.get().movedBy(forward);
        }
        return squares;
    }

    private List<Square> captures(Board board, Square origin, PieceColor color) {
        return Stream.of(new Displacement(-1, forwardRows(color)), new Displacement(1, forwardRows(color)))
                .map(origin::movedBy)
                .flatMap(Optional::stream)
                .filter(square -> board.hasRivalOf(color, square))
                .toList();
    }

    private int forwardRows(PieceColor color) {
        return color == PieceColor.WHITE ? 1 : -1;
    }

    private boolean isInInitialRow(Square origin, PieceColor color) {
        return origin.row() == (color == PieceColor.WHITE ? WHITE_INITIAL_ROW : BLACK_INITIAL_ROW);
    }
}
