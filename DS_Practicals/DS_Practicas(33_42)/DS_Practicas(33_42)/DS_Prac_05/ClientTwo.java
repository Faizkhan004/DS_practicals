import java.io.*;
import java.net.*;

public class ClientTwo {
    public static void main(String args[]) {
        try {
            Socket serverSocket = new Socket("localhost", 7000);
            PrintStream out = new PrintStream(serverSocket.getOutputStream(), true);

            Socket s2 = new Socket("localhost", 7001);

            BufferedReader in2 = new BufferedReader(
                    new InputStreamReader(s2.getInputStream()));
            PrintStream out2 = new PrintStream(s2.getOutputStream(), true);

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(System.in));

            String str;

            while (true) {
                System.out.println("[ClientTwo] Waiting for Token...");
                str = in2.readLine();

                if (str == null) break;

                if (str.equalsIgnoreCase("Token")) {
                    System.out.println("\n[ClientTwo] Do you want to send data? (Yes/No)");
                    String choice = br.readLine();

                    if (choice.equalsIgnoreCase("Yes")) {
                        System.out.print("Enter data: ");
                        String data = br.readLine();
                        out.println("ClientTwo: " + data);
                    }

                    out2.println("Token"); // return token
                }
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
