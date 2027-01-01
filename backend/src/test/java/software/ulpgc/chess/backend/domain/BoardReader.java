package software.ulpgc.chess.backend.domain;

import java.util.Map;

import static java.util.Map.entry;

/** Lee un tablero escrito en notación FEN: filas de la 8 a la 1, minúsculas para negras y números para casillas vacías. */
class BoardReader {
    private static final Map<Character, PieceType> TYPES = Map.ofEntries(
            entry('k', PieceType.KING), entry('q', PieceType.QUEEN), entry('r', PieceType.ROOK),
            entry('b', PieceType.BISHOP), entry('n', PieceType.KNIGHT), entry('p', PieceType.PAWN));

    static Board read(String text) {
        Board board = Board.empty();
        String[] rows = text.split("/");
        for (int index = 0; index < rows.length; index++) {
            board = withRow(board, rows[index], 7 - index);
        }
        return board;
    }

    private static Board withRow(Board board, String text, int row) {
        int column = 0;
        for (char symbol : text.toCharArray()) {
            if (Character.isDigit(symbol)) {
                column += Character.getNumericValue(symbol);
            } else {
                board = board.withPiece(pieceFrom(symbol), new Square(column, row));
                column++;
            }
        }
        return board;
    }

    private static Piece pieceFrom(char symbol) {
        PieceColor color = Character.isUpperCase(symbol) ? PieceColor.WHITE : PieceColor.BLACK;
        return new Piece(color, TYPES.get(Character.toLowerCase(symbol)));
    }
}
