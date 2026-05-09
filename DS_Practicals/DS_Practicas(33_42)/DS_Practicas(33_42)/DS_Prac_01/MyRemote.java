import java.rmi.*;

public interface MyRemote extends Remote {
    String processData(String input) throws RemoteException;
}
