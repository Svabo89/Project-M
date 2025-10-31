
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Consumes the https://official-joke-api.appspot.com/jokes/programming/random
 * API.
 *
 * Note: Starting with JDK 11, Java provides a new API for performing HTTP
 * requests, which is meant as a replacement for the HttpUrlConnection, the
 * HttpClient API.
 *
 * @author Kristina Marasovic [kristina.marasovic@croatia.rit.edu]
 */
public class JokeClient {

    public static String get() {
        String joke = null;
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("https://official-joke-api.appspot.com/jokes/programming/random"))
                    .GET()
                    .build();

            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            joke = response.body();

        } catch (URISyntaxException | IOException | InterruptedException ex) {
            Logger.getLogger(JokeClient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return joke;
    }
}
