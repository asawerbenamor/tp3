package packageserveur;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import packageclient.ClientProcess;

public class ServeurMT {

    private static int compteurClients = 0; // Numérotation des clients

    public static void main(String[] args) {
        try {
            // Démarrer le serveur sur le port 1234
            ServerSocket serverSocket = new ServerSocket(1234);
            System.out.println(" Serveur démarré sur le port 1234...");
            System.out.println("En attente de connexions clients...\n");

            while (true) {
                // Attente d’un nouveau client
                Socket socket = serverSocket.accept();

                // Numéro d’ordre du client
                compteurClients++;

                // Afficher les infos du client
                System.out.println("=== Nouveau client connecté ===");
                System.out.println("Client n°" + compteurClients);
                System.out.println("Adresse : " + socket.getRemoteSocketAddress());
                System.out.println("===============================\n");

                // Créer et lancer un thread pour ce client
                ClientProcess client = new ClientProcess(socket, compteurClients);
                client.start();
            }

        } catch (IOException e) {
            System.err.println("Erreur serveur : " + e.getMessage());
        }
    }
}
