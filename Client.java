import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.*;
import java.util.Scanner;

/*
  Initializes client side, allows user to send messages to the server

  Jack Huckins
 */

public class Client {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket();
        socket.connect(new InetSocketAddress("127.0.0.1", 5001), 1000);
        System.out.println("Successful Connection");

        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        Scanner userInput = new Scanner(System.in);
        boolean quit = false;

        while (!quit) {
            System.out.print("Enter your message, 0 to quit: ");
            String message = userInput.nextLine();
            if (message.equals("0")) quit=true;
            out.writeUTF(message);
            String response = in.readUTF();
            System.out.println(response);
        }
        out.writeUTF("Client quit.");
        String serverMessage = in.readUTF();
        System.out.println("Server Message Received: "+ serverMessage);

        in.close();
        out.close();
        socket.close();
    }
}
