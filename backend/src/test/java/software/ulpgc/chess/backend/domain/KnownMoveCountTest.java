package software.ulpgc.chess.backend.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Compara cuántas secuencias de jugadas hay desde una posición con los valores publicados (pruebas "perft"). */
class KnownMoveCountTest {
    private final LegalMoveFinder legalMoveFinder = LegalMoveFinder.create();

    @ParameterizedTest(name = "{0}: {3} secuencias de {2} jugadas")
    @CsvSource({
            "Inicio,        rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR,                1, 20",
            "Inicio,        rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR,                2, 400",
            "Inicio,        rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR,                3, 8902",
            "Enroques,      r3k2r/p1ppqpb1/bn2pnp1/3PN3/1p2P3/2N2Q1p/PPPBBPPP/R3K2R,    1, 48",
            "Enroques,      r3k2r/p1ppqpb1/bn2pnp1/3PN3/1p2P3/2N2Q1p/PPPBBPPP/R3K2R,    2, 2039",
            "Enroques,      r3k2r/p1ppqpb1/bn2pnp1/3PN3/1p2P3/2N2Q1p/PPPBBPPP/R3K2R,    3, 97862",
            "Al paso,       8/2p5/3p4/KP5r/1R3p1k/8/4P1P1/8,                            3, 2812",
            "Al paso,       8/2p5/3p4/KP5r/1R3p1k/8/4P1P1/8,                            4, 43238",
            "Promociones,   rnbq1k1r/pp1Pbppp/2p5/8/2B5/8/PPP1NnPP/RNBQK2R,             2, 1486",
            "Promociones,   rnbq1k1r/pp1Pbppp/2p5/8/2B5/8/PPP1NnPP/RNBQK2R,             3, 62379"
    })
    void matchesThePublishedValue(String name, String board, int length, long expectedCount) {
        GamePosition position = new GamePosition(BoardReader.read(board), PieceColor.WHITE);

        assertEquals(expectedCount, countSequences(position, length));
    }

    private long countSequences(GamePosition position, int length) {
        if (length == 1) {
            return legalMoveFinder.legalMovesIn(position).size();
        }
        return legalMoveFinder.legalMovesIn(position).stream()
                .mapToLong(move -> countSequences(position.after(move), length - 1))
                .sum();
    }
}
