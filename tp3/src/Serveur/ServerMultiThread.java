package Serveur;

import java.io.*;
import java.net.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ServerMultiThread {
    public static void main(String[] args) {
        int port = 1234; 
        AtomicInteger clientCount = new AtomicInteger(0); 

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("=== Serveur multi-thread démarré sur le port " + port + " ===");

            while (true) {
                Socket socket = serverSocket.accept(); 
                int clientNumber = clientCount.incrementAndGet(); 

                System.out.println("Client n°" + clientNumber + " connecté depuis : " + socket.getRemoteSocketAddress());

                
                ClientHandler handler = new ClientHandler(socket, clientNumber);
                handler.start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
