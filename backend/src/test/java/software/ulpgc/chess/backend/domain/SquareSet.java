package software.ulpgc.chess.backend.domain;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** Compara casillas en las pruebas sin que importe el orden. */
class SquareSet {
    static Set<Square> of(String... names) {
        return Stream.of(names).map(Square::of).collect(Collectors.toSet());
    }

    static Set<Square> of(Collection<Square> squares) {
        return Set.copyOf(squares);
    }
}
