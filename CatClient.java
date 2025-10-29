


import java.rmi.*;
import java.rmi.registry.*;
public class CatClient {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java CatClient <filename>");
            return;
        }

        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            CatInterface cat = (CatInterface) registry.lookup("CatServer");

            if (cat.openFile(args[0])) {
                String line;
                while ((line = cat.nextLine()) != null) {
                    System.out.println(line);
                }
                cat.closeFile();
            } else {
                System.out.println("Could not open file: " + args[0]);
            }
        } catch (Exception e) {
            System.err.println("Client error: " + e.getMessage());
        }
    }
}