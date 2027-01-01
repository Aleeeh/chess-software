package software.ulpgc.chess.backend.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Torre, alfil y dama: avanzan en línea hasta que otra pieza les corta el paso. */
public class SlidingPieceMovement implements PieceMovement {
    private final List<Displacement> directions;

    public SlidingPieceMovement(List<Displacement> directions) {
        this.directions = directions;
    }

    @Override
    public List<Square> reachableSquares(Board board, Square origin, PieceColor color) {
        return directions.stream()
                .flatMap(direction -> squaresInLine(board, origin, color, direction).stream())
                .toList();
    }

    private List<Square> squaresInLine(Board board, Square origin, PieceColor color, Displacement direction) {
        List<Square> squares = new ArrayList<>();
        Optional<Square> next = origin.movedBy(direction);
        while (next.isPresent() && board.isEmpty(next.get())) {
            squares.add(next.get());
            next = next.get().movedBy(direction);
        }
        next.filter(square -> board.hasRivalOf(color, square)).ifPresent(squares::add);
        return squares;
    }
}
