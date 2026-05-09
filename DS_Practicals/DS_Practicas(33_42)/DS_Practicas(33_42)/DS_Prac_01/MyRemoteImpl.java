import java.rmi.*;
import java.rmi.server.*;

public class MyRemoteImpl extends UnicastRemoteObject implements MyRemote {

    MyRemoteImpl() throws RemoteException {
        super();
    }

    public String processData(String input) throws RemoteException {

        // Multi-threading
        Thread t = new Thread(() -> {
            System.out.println("Processing: " + input);
        });
        t.start();

        return "Received: " + input;
    }
}
