import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorClient {
    public static void main(String[] args) {
        
        // 1. CHANGE THIS IP to your Azure VM's Public IP
        String host = "4.240.102.26"; 

        try {
            System.out.println("Connecting to Azure Server at " + host + "...");

            // Connect to the registry at port 1099
            Registry registry = LocateRegistry.getRegistry(host, 1099);
            
            // Get the object
            Calculator stub = (Calculator) registry.lookup("CalculatorService");
            
            // Call the remote method
            int result = stub.add(500, 250);
            
            System.out.println("Success! Response from Cloud: " + result);
            
        } catch (Exception e) {
            System.err.println("Client Error: " + e.toString());
            e.printStackTrace();
        }
    }
}