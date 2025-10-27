package RMIServer;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;

public class patServer {
    public static void main(String[] args)
    {
        try
        {
            PatientImpl rmiObj = new PatientImpl ();
            LocateRegistry.createRegistry(1233);
            Naming.rebind ("rmi://localhost:1233/pat", rmiObj);
            System.out.println ("RMI server is ready!");
        }
        catch (Exception e)
        {
            System.out.println ("RMI Server is failed because " + e);
        }
    }
}
