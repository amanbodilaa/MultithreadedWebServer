import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class HttpServer {

    public static void main(String[] args) {
        int port = 8010; // Initializing port
        System.out.println("HTTP Server started on port " + port);

        try (ServerSocket serverSocket = new ServerSocket(port)) { // Create server socket

            while (true) {
                Socket clientSocket = serverSocket.accept(); // Accept client connection

                // Thread per request
                Thread thread = new Thread(() -> handleClient(clientSocket)); //create thread to handle client
                thread.start(); //start thread
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void handleClient(Socket clientSocket) { // Handle client request
        try (
            BufferedReader reader =
                new BufferedReader(new InputStreamReader(clientSocket.getInputStream())); //create input stream
            OutputStream outputStream = clientSocket.getOutputStream() //create output stream
        ) {

            // Read HTTP request
            String requestLine = reader.readLine();
            System.out.println("Request: " + requestLine);

            String responseBody = "Hello from Java HTTP Server";

            String httpResponse =
                    "HTTP/1.1 200 OK\r\n" +
                    "Content-Type: text/plain\r\n" +
                    "Content-Length: " + responseBody.length() + "\r\n" +
                    "Connection: close\r\n" +
                    "\r\n" +
                    responseBody;

            outputStream.write(httpResponse.getBytes(StandardCharsets.UTF_8)); //sending response in bytes
            outputStream.flush(); //flushing output stream

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                clientSocket.close(); //closing client socket
            } catch (IOException ignored) {}
        }
    }
}
