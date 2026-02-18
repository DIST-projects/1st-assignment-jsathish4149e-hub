import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class CalculatorServer implements Calculator {

    // Implement the interface method
    public int add(int x, int y) {
        System.out.println("Client connected! Calculating: " + x + " + " + y);
        return x + y;
    }

    public static void main(String[] args) {
        try {
            System.out.println("Starting RMI Server...");

            CalculatorServer obj = new CalculatorServer();
            
            // CRITICAL: Export object on port 1100 (Matches your Azure Rule 330)
            // If you don't do this, RMI picks a random port and the firewall blocks it.
            Calculator stub = (Calculator) UnicastRemoteObject.exportObject(obj, 1100);

            // Start the registry on port 1099 (Matches your Azure Rule 320)
            Registry registry = LocateRegistry.createRegistry(1099);
            
            // Bind the object to a name
            registry.bind("CalculatorService", stub);

            System.out.println("Server ready! Listening on ports 1099 & 1100.");
            System.out.println("Don't forget to run with -Djava.rmi.server.hostname=YOUR_PUBLIC_IP");
            
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}