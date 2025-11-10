package Module4;

import java.io.*;
import java.net.*;

public class FineServer {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("📡 Fine Server started. Waiting for client...");

            Socket socket = serverSocket.accept();
            System.out.println("✅ Client connected!");

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            String fineDetails = in.readLine();
            System.out.println("💰 Received Fine Details: " + fineDetails);

            in.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

