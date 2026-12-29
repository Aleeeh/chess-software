package software.ulpgc.chess.frontend;

import java.util.Map;

public record FrontendConfiguration(int port) {
    private static final String PORT_VARIABLE = "CHESS_FRONTEND_PORT";
    private static final String DEFAULT_PORT = "8080";

    public static FrontendConfiguration from(Map<String, String> environment) {
        return new FrontendConfiguration(parsePort(environment.getOrDefault(PORT_VARIABLE, DEFAULT_PORT)));
    }

    private static int parsePort(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(PORT_VARIABLE + " debe ser un número, pero vale: " + text, e);
        }
    }
}
