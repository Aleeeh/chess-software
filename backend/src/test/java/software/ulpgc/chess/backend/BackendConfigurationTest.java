package software.ulpgc.chess.backend;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BackendConfigurationTest {
    @Test
    void usesDefaultPortWhenEnvironmentIsEmpty() {
        assertEquals(7070, BackendConfiguration.from(Map.of()).port());
    }

    @Test
    void usesPortFromEnvironment() {
        assertEquals(9000, BackendConfiguration.from(Map.of("CHESS_BACKEND_PORT", "9000")).port());
    }

    @Test
    void rejectsPortThatIsNotANumber() {
        Map<String, String> environment = Map.of("CHESS_BACKEND_PORT", "abc");

        assertThrows(IllegalArgumentException.class, () -> BackendConfiguration.from(environment));
    }
}
