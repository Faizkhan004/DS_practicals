import java.io.*;
import java.net.*;

public class MutualServer implements Runnable {
    Socket socket;

    public MutualServer(Socket socket) {
        this.socket = socket;
    }

    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(7000);
            System.out.println("Server Started on port 7000...");

            while (true) {
                Socket client = ss.accept();
                System.out.println("Client Connected: " + client);

                Thread t = new Thread(new MutualServer(client));
                t.start();
            }
        } catch (IOException e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }

    public void run() {
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String msg;
            while ((msg = in.readLine()) != null) {
                System.out.println("Received: " + msg);
            }

        } catch (IOException e) {
            System.out.println("Client Disconnected.");
        }
    }
}
