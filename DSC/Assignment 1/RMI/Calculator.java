import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Calculator extends Remote {
    // This is the method the client will call
    int add(int x, int y) throws RemoteException;
}