

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Servidor {
    public static void main(String[] args) {
        try {
            // Crear instancia del servicio remoto
            ServicioRemoto servicio = new ServicioRemotoImpl();

            // Crear el registro RMI en el puerto 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // Registrar el servicio remoto con un nombre
            registry.rebind("SaludoRMI", servicio);

            System.out.println("Servidor RMI listo en puerto 1099...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
