import java.net.*;
import java.io.*;

public class TCPServer {
    public static void main(String[] args) {

        try {
            ServerSocket server = new ServerSocket(5000);

            System.out.println("Server waiting for client...");

            Socket socket = server.accept();

            System.out.println("Client connected!");

            DataInputStream in = new DataInputStream(
                    socket.getInputStream());

            DataOutputStream out = new DataOutputStream(
                    socket.getOutputStream());

            String message = in.readUTF();

            System.out.println("Client says: " + message);

            out.writeUTF("Hello Client! Message received.");

            socket.close();
            server.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}