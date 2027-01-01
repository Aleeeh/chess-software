package software.ulpgc.chess.backend.domain;

/** Aplica una jugada al tablero, también cuando afecta a algo más que a la pieza que se mueve. */
class MoveExecutor {
    Board boardAfter(Move move, Board board) {
        Board movedBoard = board.withMove(move);
        return move.promotion()
                .map(type -> withPromotedPawn(movedBoard, move.destination(), type))
                .orElse(movedBoard);
    }

    private Board withPromotedPawn(Board board, Square square, PieceType type) {
        PieceColor color = board.pieceAt(square).orElseThrow().color();
        return board.withPiece(new Piece(color, type), square);
    }
}
