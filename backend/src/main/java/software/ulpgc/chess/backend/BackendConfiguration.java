package software.ulpgc.chess.backend;

import java.util.Map;

public record BackendConfiguration(int port) {
    private static final String PORT_VARIABLE = "CHESS_BACKEND_PORT";
    private static final String DEFAULT_PORT = "7070";

    public static BackendConfiguration from(Map<String, String> environment) {
        return new BackendConfiguration(parsePort(environment.getOrDefault(PORT_VARIABLE, DEFAULT_PORT)));
    }

    private static int parsePort(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(PORT_VARIABLE + " debe ser un número, pero vale: " + text, e);
        }
    }
}
