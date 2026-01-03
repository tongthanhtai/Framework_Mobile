package utils;

import managers.FileReaderManager;

import javax.ws.rs.core.UriBuilder;
import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class TelegramBotMessageSender {
    private static final String TOKEN = FileReaderManager.getInstance().getConfigReader().getTokenTelegramBot();
    private static final String CHAT_ID_GROUP_MOBILE = FileReaderManager.getInstance().getConfigReader()
            .getChatIDGroupMobile();

    public void sendMessageToGroupMobile(String message) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5))
                .version(HttpClient.Version.HTTP_2).build();

        UriBuilder builder = UriBuilder.fromUri("https://api.telegram.org").path("/{token}/sendMessage")
                .queryParam("chat_id", CHAT_ID_GROUP_MOBILE).queryParam("text", message);

        HttpRequest request = HttpRequest.newBuilder().uri(builder.build("bot" + TOKEN)).GET().build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println(response.statusCode());
        System.out.println(response.body());
    }
}