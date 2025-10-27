package RMIClient;

import RMIServer.PatientInterface;

import java.rmi.Naming;
import java.util.Scanner;

public class MedClient {

    public static void main(String[] args)
    {
        try
        {
            PatientInterface welcomeInt = (PatientInterface) Naming.lookup("rmi://localhost:1233/pat");
            System.out.println ("RMI client is ready!");
            Scanner input = new Scanner(System.in);
            int choix = 0;

            while (true) {
                System.out.println ("entrer choix");
                System.out.println ("1. ajouter patient");
                System.out.println ("2. affichage par id");
                System.out.println ("3. quitter");
                choix = input.nextInt();
                switch (choix) {


                    case 1:
                        System.out.println("Enter Patient ID: ");
                        int id = input.nextInt();
                        System.out.println("Enter Patient Name: ");
                        String infor;
                        while (true) {
                            infor = input.nextLine();
                            if (infor != "") {
                                break;
                            }
                        }

                        String res = welcomeInt.addPatient(id, infor);
                        System.out.println(res);
                        System.out.println("ajouté");
                        break;
                    case 2:
                        System.out.println("Enter Patient ID: ");
                        int idr = input.nextInt();
                        System.out.println(welcomeInt.getPatientById(idr));
                        break;
                    case 3:
                        System.out.println("quiter");
                        return;
                    default:
                        break;

                }
            }


        }
        catch (Exception e)
        {
            System.out.println ("RMI Client is failed because " + e);
        }
    }
}
