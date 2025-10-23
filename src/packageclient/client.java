package packageclient;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;

public class client {
    public static void main(String[] args) {
        try {
            // Adresse du serveur (localhost ou IP sur LAN)
            InetAddress serveurAdresse = InetAddress.getByName("localhost");
            InetSocketAddress socketAdresse = new InetSocketAddress(serveurAdresse, 1234);

            // Connexion au serveur
            Socket socket = new Socket();
            socket.connect(socketAdresse, 5000);

            // Récupérer l'adresse IP locale du client
            InetAddress clientAdresse = socket.getLocalAddress();

            System.out.println("✅ Connecté au serveur sur " + serveurAdresse.getHostAddress() + " port 1234.");
            System.out.println("🌐 Mon adresse IP locale : " + clientAdresse.getHostAddress());

            // Lire le message du serveur
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String message = in.readLine();
            System.out.println("📩 Message du serveur : " + message);

            // Fermeture des flux et de la connexion
            in.close();
            socket.close();
            System.out.println("🔒 Connexion fermée.");

        } catch (IOException e) {
            System.err.println("❌ Erreur client : " + e.getMessage());
        }
    }
}
