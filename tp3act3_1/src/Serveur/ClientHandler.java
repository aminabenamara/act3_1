package Serveur;

import java.io.*;
import java.net.*;

public class ClientHandler extends Thread {
    private Socket socket;
    private int clientNumber;

    public ClientHandler(Socket socket, int clientNumber) {
        this.socket = socket;
        this.clientNumber = clientNumber;
    }

    public void run() {
        try {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            out.println("Bienvenue, vous êtes le client n°" + clientNumber);

            String message;
            while ((message = in.readLine()) != null) {
                System.out.println("Message reçu du client n°" + clientNumber + " : " + message);
                out.println("Serveur a reçu : " + message);
            }

            socket.close();
            System.out.println("Client n°" + clientNumber + " déconnecté.");

        } catch (IOException e) {
            System.out.println("Erreur avec le client n°" + clientNumber);
        }
    }
}
