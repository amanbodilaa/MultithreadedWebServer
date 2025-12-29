import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class HttpClient {

    //creating multiple threads to send requests to server
    public static void main(String[] args) {

        for (int i = 0; i < 50; i++) {
            new Thread(() -> sendRequest()).start();
        }
    }

    //method to send request to server
    private static void sendRequest() {
        int port = 8010; //defining port number

        try {
            InetAddress address = InetAddress.getByName("localhost"); //getting localhost address
            Socket socket = new Socket(address, port); //creating socket

            try (
                PrintWriter toServer =
                    new PrintWriter(socket.getOutputStream(), true); //print writer to send request
                BufferedReader fromServer =
                    new BufferedReader(new InputStreamReader(socket.getInputStream())) //buffered reader to read response
            ) {

                // HTTP GET request
                toServer.println("GET / HTTP/1.1");
                toServer.println("Host: localhost");
                toServer.println("Connection: close");
                toServer.println(); // blank line required by HTTP

                String line;
                while ((line = fromServer.readLine()) != null) {
                    System.out.println(line);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
