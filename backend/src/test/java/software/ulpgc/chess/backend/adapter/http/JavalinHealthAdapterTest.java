package software.ulpgc.chess.backend.adapter.http;

import io.javalin.Javalin;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JavalinHealthAdapterTest {
    private static final int ANY_FREE_PORT = 0;

    private Javalin server;

    @BeforeEach
    void startServer() {
        JavalinHealthAdapter healthAdapter = new JavalinHealthAdapter();
        server = Javalin.create(javalin -> healthAdapter.addRoutesTo(javalin.routes)).start(ANY_FREE_PORT);
    }

    @AfterEach
    void stopServer() {
        server.stop();
    }

    @Test
    void answersOkWhenServerIsRunning() throws IOException, InterruptedException {
        HttpResponse<String> response = get("/health");

        assertEquals(200, response.statusCode());
        assertEquals("OK", response.body());
    }

    private HttpResponse<String> get(String path) throws IOException, InterruptedException {
        URI uri = URI.create("http://localhost:" + server.port() + path);
        try (HttpClient client = HttpClient.newHttpClient()) {
            return client.send(HttpRequest.newBuilder(uri).build(), HttpResponse.BodyHandlers.ofString());
        }
    }
}
