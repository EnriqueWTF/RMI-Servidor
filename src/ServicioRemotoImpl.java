
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ServicioRemotoImpl extends UnicastRemoteObject implements ServicioRemoto {

    public ServicioRemotoImpl() throws RemoteException {
        super();
    }

    @Override
    public String saludar(String nombre) throws RemoteException {
        return "Hola " + nombre + ", saludo desde el SERVIDOR RMI";
    }
}
