package software.ulpgc.chess.backend.adapter.http;

import io.javalin.config.RoutesConfig;
import io.javalin.http.Context;

public class JavalinHealthAdapter {
    public void addRoutesTo(RoutesConfig routes) {
        routes.get("/health", this::reportHealth);
    }

    private void reportHealth(Context context) {
        context.result("OK");
    }
}
