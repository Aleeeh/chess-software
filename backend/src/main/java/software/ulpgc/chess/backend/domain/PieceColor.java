package software.ulpgc.chess.backend.domain;

public enum PieceColor {
    WHITE, BLACK;

    public PieceColor rival() {
        return this == WHITE ? BLACK : WHITE;
    }
}
