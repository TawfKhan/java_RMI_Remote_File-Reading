
import java.rmi.*;
import java.rmi.server.*;
import java.rmi.registry.*;
import java.io.*;

public class CatServer extends UnicastRemoteObject implements CatInterface {

    private BufferedReader reader = null;

    public CatServer() throws RemoteException {
        super();
    }

    @Override
    public boolean openFile(String filename) throws RemoteException {
        // Close any previous file
        closeFile();

        try {
            File myFile = new File(filename);
            if (myFile.canRead() && myFile.isFile()) {
                reader = new BufferedReader(new FileReader(myFile));
                return true;
            }
        } catch (Exception e) {
            // Server continues
        }
        return false;
    }

    @Override
    public String nextLine() throws RemoteException {
        if (reader == null) return null;
        try {
            String line = reader.readLine();
            if (line == null) {
                closeFile();  // Auto-close on EOF
            }
            return line;
        } catch (IOException e) {
            closeFile();
            return null;
        }
    }

    @Override
    public boolean closeFile() throws RemoteException {
        if (reader != null) {
            try {
                reader.close();
                reader = null;
                return true;
            } catch (IOException e) {
                reader = null;
                return false;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            CatServer server = new CatServer();
            Naming.bind("CatServer", server);
            System.out.println("CatServer is ready.");
        } catch (Exception e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}