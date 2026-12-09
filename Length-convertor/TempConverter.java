import java.rmi.Remote;
import java.rmi.RemoteException;

public interface TempConverter extends Remote {
    double celsiusToFahrenheit(double c) throws RemoteException;
    double fahrenheitToCelsius(double f) throws RemoteException;
    double celsiusToKelvin(double c) throws RemoteException;
    double kelvinToCelsius(double k) throws RemoteException;
    double fahrenheitToKelvin(double f) throws RemoteException;
}