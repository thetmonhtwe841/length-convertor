import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class TempConverterImpl extends UnicastRemoteObject implements TempConverter {

    public TempConverterImpl() throws RemoteException {
        super();
    }

    @Override
    public double celsiusToFahrenheit(double c) throws RemoteException {
        return (c * 9 / 5) + 32;
    }

    @Override
    public double fahrenheitToCelsius(double f) throws RemoteException {
        return (f - 32) * 5 / 9;
    }

    @Override
    public double celsiusToKelvin(double c) throws RemoteException {
        return c + 273.15;
    }

    @Override
    public double kelvinToCelsius(double k) throws RemoteException {
        return k - 273.15;
    }

    @Override
    public double fahrenheitToKelvin(double f) throws RemoteException {
        return (f - 32) * 5 / 9 + 273.15;
    }
}