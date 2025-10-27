package RMIServer;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class StudentGradeImpl extends UnicastRemoteObject implements StudentGradeInterface {

     int nombre;
    public StudentGradeImpl( int nombre) throws RemoteException {
        this.nombre = (int) ((Math.random()*10)+10); // 0-1 -> 10-20
    }

    @Override
    public double getStudentGrade(int StudentID, String SubjectName) throws RemoteException {
        System.out.println("I am asked to say \'"+ StudentID+"\'"  +SubjectName+"\'" + this.nombre);
        return nombre;
    }
}
