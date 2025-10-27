package RMIClient;

import java.rmi.Naming;
import RMIServer.StudentGradeInterface;
public class RMIclient
{
        public static void main(String[] args)
        {
            try
            {
                StudentGradeInterface welcomeInt = (StudentGradeInterface) Naming.lookup("rmi://localhost:1233/grade");
                System.out.println ("RMI client is ready!");
                System.out.println(welcomeInt.getStudentGrade(123,"java"));
                System.out.println(welcomeInt.getStudentGrade(124,"js"));
            }
            catch (Exception e)
            {
                System.out.println ("RMI Client is failed because " + e);
            }
        }
}