import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ChatClient {

    public static void main(String[] args) {

        try {
            // Connect to Person 1's server
            Socket socket = new Socket("192.168.137.1", 5000);

            System.out.println("Connected to Group Chat!");
            System.out.println("Type 'exit' to leave the chat.");
            System.out.println("--------------------------------");

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

            Scanner sc = new Scanner(System.in);

            // Receive messages
            Thread receiveThread = new Thread(() -> {
                try {
                    String message;

                    while ((message = in.readLine()) != null) {
                        System.out.println(message);
                    }

                } catch (IOException e) {
                    System.out.println("Disconnected from server.");
                }
            });

            receiveThread.setDaemon(true);
            receiveThread.start();

            // Send messages
            while (true) {
                String message = sc.nextLine();

                out.println(message);

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }
            }

            socket.close();
            sc.close();

            System.out.println("You left the chat.");

        } catch (IOException e) {
            System.out.println("Unable to connect to server!");
            System.out.println(e.getMessage());
        }
    }
}