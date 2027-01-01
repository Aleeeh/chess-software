package software.ulpgc.chess.backend.domain;

import java.util.List;
import java.util.stream.Stream;

/** Jugadas en las que una pieza va a una casilla según su movimiento. */
public class OrdinaryMoveFinder implements MoveFinder {
    private final PromotionRule promotionRule = new PromotionRule();

    @Override
    public List<Move> movesIn(GamePosition position) {
        return position.board().squaresOf(position.turn()).stream()
                .flatMap(origin -> movesFrom(origin, position.board()))
                .toList();
    }

    private Stream<Move> movesFrom(Square origin, Board board) {
        PieceType type = board.pieceAt(origin).orElseThrow().type();
        return board.reachableSquaresFrom(origin).stream()
                .map(destination -> new Move(origin, destination))
                .flatMap(move -> promotionRule.applyTo(move, type));
    }
}
