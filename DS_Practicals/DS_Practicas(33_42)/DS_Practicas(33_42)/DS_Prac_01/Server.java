import java.rmi.registry.*;

public class Server {
    public static void main(String[] args) {
        try {
            MyRemoteImpl obj = new MyRemoteImpl();

            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("MyService", obj);

            System.out.println("Server Started...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
