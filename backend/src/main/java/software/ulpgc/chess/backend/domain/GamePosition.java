package software.ulpgc.chess.backend.domain;

/** Situación de la partida en un momento dado: el tablero y a quién le toca. */
public record GamePosition(Board board, PieceColor turn) {
    private static final MoveExecutor MOVE_EXECUTOR = new MoveExecutor();

    public static GamePosition initial() {
        return new GamePosition(Board.initial(), PieceColor.WHITE);
    }

    public GamePosition after(Move move) {
        return new GamePosition(MOVE_EXECUTOR.boardAfter(move, board), turn.rival());
    }
}
