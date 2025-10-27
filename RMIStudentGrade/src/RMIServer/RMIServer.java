package RMIServer;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class RMIServer
{
    public static void main(String[] args)
    {
        try
        {
            int nombre = 0;
            StudentGradeImpl rmiObj = new StudentGradeImpl (nombre);
            LocateRegistry.createRegistry(1233);
            Naming.rebind ("rmi://localhost:1233/grade", rmiObj);
            System.out.println ("RMI server is ready!");
            System.out.println ("grade : " + rmiObj.nombre);
        }
        catch (Exception e)
        {
            System.out.println ("RMI Server is failed because " + e);
        }
    }
}
