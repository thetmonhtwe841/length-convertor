import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server2 {

    public static void main(String[] args) {
        try {
            TempConverterImpl converter = new TempConverterImpl();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("TempConverter", converter);

            System.out.println("RMI Temperature Server is running...");
            System.out.println("Waiting for GUI Clients to connect...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}