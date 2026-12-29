package software.ulpgc.chess.frontend;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FrontendConfigurationTest {
    @Test
    void usesDefaultPortWhenEnvironmentIsEmpty() {
        assertEquals(8080, FrontendConfiguration.from(Map.of()).port());
    }

    @Test
    void usesPortFromEnvironment() {
        assertEquals(9000, FrontendConfiguration.from(Map.of("CHESS_FRONTEND_PORT", "9000")).port());
    }

    @Test
    void rejectsPortThatIsNotANumber() {
        Map<String, String> environment = Map.of("CHESS_FRONTEND_PORT", "abc");

        assertThrows(IllegalArgumentException.class, () -> FrontendConfiguration.from(environment));
    }
}
