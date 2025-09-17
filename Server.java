import java.io.*;
import java.net.*;


/*
Creates server side, receives message from client and sends a confirmation that the message was received

Jack Huckins
 */
public class Server {

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(5001);
        System.out.println("Listening for clients...");
        Socket clientSocket = serverSocket.accept();
        String clientSocketIP = clientSocket.getInetAddress().getHostAddress().toString();
        int clientSocketPort = clientSocket.getPort();
        System.out.println("Client connected! IP:" + clientSocketIP + ", Port:" + clientSocketPort);

        DataInputStream in = new DataInputStream(clientSocket.getInputStream());
        DataOutputStream out = new DataOutputStream(clientSocket.getOutputStream());

        boolean client = true;

        while (client) {
            String clientMessage = in.readUTF();
            if (clientMessage.equals("0")) client = false;
            System.out.println("Message received: " + clientMessage);
            String serverMessage = "Server Message Recieved: Server received message '"+clientMessage+"'";
            System.out.println("Server sending confirmation.");
            out.writeUTF(serverMessage);
        }

        String serverMessage = "Confirmed client quit.";
        System.out.println(serverMessage);
        System.out.println("Server sending confirmation.");
        out.writeUTF(serverMessage);

        in.close();
        out.close();
        serverSocket.close();
        clientSocket.close();
    }

}
