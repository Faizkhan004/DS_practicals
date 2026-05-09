import java.io.*;
import java.net.*;

public class ClientOne {
    public static void main(String args[]) {
        try {
            Socket serverSocket = new Socket("localhost", 7000);
            PrintStream out = new PrintStream(serverSocket.getOutputStream(), true);

            ServerSocket ss = new ServerSocket(7001);
            System.out.println("ClientOne waiting for ClientTwo...");
            Socket s1 = ss.accept();

            BufferedReader in1 = new BufferedReader(
                    new InputStreamReader(s1.getInputStream()));
            PrintStream out1 = new PrintStream(s1.getOutputStream(), true);

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(System.in));

            String str = "Token";

            while (true) {
                if (str.equalsIgnoreCase("Token")) {
                    System.out.println("\n[ClientOne] Do you want to send data? (Yes/No)");
                    str = br.readLine();

                    if (str.equalsIgnoreCase("Yes")) {
                        System.out.print("Enter data: ");
                        String data = br.readLine();
                        out.println("ClientOne: " + data);
                    }

                    out1.println("Token"); // pass token
                }

                System.out.println("[ClientOne] Waiting for Token...");
                str = in1.readLine();

                if (str == null) break;
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
