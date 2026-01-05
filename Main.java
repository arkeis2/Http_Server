import java.io.*;
import java.net.*;

public class Main {
    public static void main(String[] args) {
        int port = 8080; // default port
        if (args.length > 0) {
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("Invalid port number. Using default port 8080.");
            }
        }

        Server server;
        try {
          server = new Server(port);
          System.out.println("Opened socket on port " + port);
        }
        catch(IllegalArgumentException e) {
          System.err.println("Invalid port number: " + port);
          return;
        }
        catch(IOException e) {
          System.err.println("Error opening socket on port " + port);
          return;
        }


        while(true) {
          try {
            server.listen();
          }
          catch (ProtocolException e) {
            System.err.println("Error parsing request");
            System.err.println(e);
          }
          catch (IOException e) {
            System.err.println("Error listening on port: " + server.getPort());
            System.err.println(e);
          }
        }

    }
}
