import java.rmi.registry.*;

public class Client {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            MyRemote stub = (MyRemote) registry.lookup("MyService");

            for (int i = 1; i <= 5; i++) {
                String response = stub.processData("Task " + i);
                System.out.println(response);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
