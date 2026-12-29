package software.ulpgc.chess.frontend;

import io.javalin.Javalin;

public class Main {
    private static final String PAGE_FOLDER = "/public";

    public static void main(String[] args) {
        FrontendConfiguration configuration = FrontendConfiguration.from(System.getenv());
        Javalin.create(javalin -> javalin.staticFiles.add(PAGE_FOLDER))
                .start(configuration.port());
    }
}
