package packageclient;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientProcess extends Thread {

    private Socket socket;
    private int numeroClient;

    public ClientProcess(Socket socket, int numeroClient) {
        this.socket = socket;
        this.numeroClient = numeroClient;
    }

    @Override
    public void run() {
        try {
            // Créer un flux de sortie vers le client
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Envoyer le numéro d’ordre au client
            out.println("Bonjour ! Vous êtes le client n°" + numeroClient);

            System.out.println("→ Message envoyé au client n°" + numeroClient);

            // Fermer la connexion après envoi
            socket.close();
        } catch (IOException e) {
            System.err.println("Erreur avec le client n°" + numeroClient + " : " + e.getMessage());
        }
    }
}
