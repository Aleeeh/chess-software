package software.ulpgc.chess.backend.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Situación de la partida en un momento dado: el tablero, a quién le toca y las jugadas que llevaron hasta aquí. */
public record GamePosition(Board board, PieceColor turn, List<Move> moves) {
    private static final MoveExecutor MOVE_EXECUTOR = new MoveExecutor();

    public GamePosition {
        moves = List.copyOf(moves);
    }

    public GamePosition(Board board, PieceColor turn) {
        this(board, turn, List.of());
    }

    public static GamePosition initial() {
        return new GamePosition(Board.initial(), PieceColor.WHITE);
    }

    public GamePosition after(Move move) {
        List<Move> newMoves = new ArrayList<>(moves);
        newMoves.add(move);
        return new GamePosition(MOVE_EXECUTOR.boardAfter(move, board), turn.rival(), newMoves);
    }

    public boolean isUntouched(Square square) {
        return moves.stream().noneMatch(move -> move.origin().equals(square) || move.destination().equals(square));
    }

    public Optional<Move> lastMove() {
        return moves.isEmpty() ? Optional.empty() : Optional.of(moves.getLast());
    }
}
