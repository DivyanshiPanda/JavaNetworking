import java.net.*;
import java.io.*;

public class TCPClient {
    public static void main(String[] args) {

        try {
            Socket socket = new Socket("localhost", 5000);

            DataInputStream in = new DataInputStream(
                    socket.getInputStream());

            DataOutputStream out = new DataOutputStream(
                    socket.getOutputStream());

            out.writeUTF("Hello Server!");

            String message = in.readUTF();

            System.out.println("Server says: " + message);

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}