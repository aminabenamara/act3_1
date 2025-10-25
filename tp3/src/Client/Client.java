package Client;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 1234;

        try (Socket socket = new Socket(host, port);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Connecté au serveur !");
            System.out.println("Message du serveur : " + in.readLine());

            // Envoi de messages
            while (true) {
                System.out.print("Vous : ");
                String msg = sc.nextLine();
                out.println(msg);
                if (msg.equalsIgnoreCase("quit")) break;
                System.out.println("Réponse serveur : " + in.readLine());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
