package software.ulpgc.chess.backend;

import io.javalin.Javalin;
import software.ulpgc.chess.backend.adapter.http.JavalinHealthAdapter;

public class Main {
    public static void main(String[] args) {
        BackendConfiguration configuration = BackendConfiguration.from(System.getenv());
        JavalinHealthAdapter healthAdapter = new JavalinHealthAdapter();
        Javalin.create(javalin -> healthAdapter.addRoutesTo(javalin.routes))
                .start(configuration.port());
    }
}
