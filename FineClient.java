package Module4;

import java.io.*;
import java.net.*;

public class FineClient {
    public static void main(String[] args) {
        while (true) {
            try (Socket socket = new Socket("localhost", 5000)) {
                System.out.println("🚀 Connected to Fine Server");

                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                String fineInfo = "BookID=B101 | Member=Akshitha | Fine=₹12.0";
                out.println(fineInfo);

                System.out.println("✅ Fine details sent to server.");
                break; // Exit loop if successful
            } catch (IOException e) {
                System.out.println("⚠️ Server not ready, retrying...");
                try { Thread.sleep(2000); } catch (InterruptedException ie) {}
            }
        }
    }
}

