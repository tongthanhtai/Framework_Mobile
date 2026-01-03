package utils;

import managers.FileReaderManager;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class TelegramBotImageSender {
    public void sendImageMobile(String pathImage) {
        String TOKEN = FileReaderManager.getInstance().getConfigReader().getTokenTelegramBot();
        String CHAT_ID_REPORT = FileReaderManager.getInstance().getConfigReader().getChatIDGroupMobile();
        String imagePath = FileReaderManager.getInstance().getConfigReader().getPathImageMobile();

        String urlString = "https://api.telegram.org/bot" + TOKEN + "/sendPhoto";

        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoOutput(true);
            connection.setRequestMethod("POST");

            // Set up image file
            File imageFile = new File(imagePath);
            FileInputStream inputStream = new FileInputStream(imageFile);


            // Set up request payload
            String boundary = "===" + System.currentTimeMillis() + "===";
            connection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);

            // Start writing request payload
            connection.getOutputStream().write(("--" + boundary + "\r\n").getBytes());
            connection.getOutputStream()
                    .write(("Content-Disposition: form-data; name=\"chat_id\"\r\n\r\n" + CHAT_ID_REPORT + "\r\n").getBytes());
            connection.getOutputStream().write(("--" + boundary + "\r\n").getBytes());
            connection.getOutputStream()
                    .write(("Content-Disposition: form-data; name=\"photo\"; filename=\"" + imageFile.getName() + "\"\r\n").getBytes());
            connection.getOutputStream().write(("Content-Type: image/jpeg\r\n\r\n").getBytes());

            // Write image data
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                connection.getOutputStream().write(buffer, 0, bytesRead);
            }
            inputStream.close();

            // Finish writing request payload
            connection.getOutputStream().write(("\r\n--" + boundary + "--\r\n").getBytes());

            // Get response
            InputStream responseStream = connection.getInputStream();
            int responseCode = connection.getResponseCode();
            System.out.println("Response Code: " + responseCode);
            responseStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}