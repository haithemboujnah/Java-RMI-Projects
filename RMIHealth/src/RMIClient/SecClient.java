package RMIClient;

import RMIServer.PatientInterface;

import java.rmi.Naming;
import java.util.Scanner;

public class SecClient {
    public static void main(String[] args)
    {
        try
        {
            PatientInterface welcomeInt = (PatientInterface) Naming.lookup("rmi://localhost:1233/pat");
            System.out.println ("RMI client is ready!");

            Scanner sc = new Scanner(System.in);

            while (true){

                System.out.println ("entrer choix");
                System.out.println ("1. affichage tous");
                System.out.println ("2. affichage par id");
                System.out.println ("3. quitter");
                int choix = sc.nextInt();
                switch (choix){
                    case 1:
                        System.out.println(welcomeInt.getAllPatients()); break;
                    case 2:
                        System.out.println("Enter Patient ID: ");
                        int idr = sc.nextInt();
                        System.out.println(welcomeInt.getPatientById(idr));break;
                    case 3:
                        System.out.println("quiter"); return;
                    default: break;

                }

            }

        }
        catch (Exception e)
        {
            System.out.println ("RMI Client is failed because " + e);
        }
    }
}
