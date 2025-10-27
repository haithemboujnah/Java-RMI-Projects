package RMIServer;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PatientImpl extends UnicastRemoteObject implements PatientInterface{

    HashMap <Integer,String> hash;

    protected PatientImpl() throws RemoteException {
         hash = new HashMap<>();
         hash.put(1,"John...");
         hash.put(2,"John...");
    }

    @Override
    public String getPatientById(int id) throws RemoteException {
        return hash.getOrDefault(id,"...");
    }

    @Override
    public List<String> getAllPatients() throws RemoteException {
        return new ArrayList<>(hash.values());
    }

    @Override
    public String addPatient(int id, String info) throws RemoteException {
        return hash.put(id,info);
    }
}
