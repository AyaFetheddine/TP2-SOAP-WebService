package ma.emsi.fetheddine.client;

import ma.emsi.fetheddine.stub.ServiceWeb;
import ma.emsi.fetheddine.stub.ServiceStudent;
import ma.emsi.fetheddine.stub.Eleve;

import java.util.List;

public class ClientServiceSoap {
    public static void main(String[] args) {
        try {
            System.out.println("=== DÉMARRAGE DU CLIENT SOAP ===");

            ServiceWeb service = new ServiceWeb();

            ServiceStudent port = service.getServiceStudentPort();

            List<Eleve> liste = port.listStudents();

            System.out.println("=== LISTE DES ÉTUDIANTS ===");
            for (Eleve etudiant : liste) {  
                System.out.println("ID: " + etudiant.getId());
                System.out.println("Nom: " + etudiant.getNom());
                System.out.println("Prénom: " + etudiant.getPrenom());
                System.out.println("Genre: " + etudiant.getGenre());
                System.out.println("---------------------------");
            }

            System.out.println("✅ Appel du service web réussi !");

        } catch (Exception e) {
            System.err.println("❌ Erreur lors de l'appel du service web: " + e.getMessage());
            e.printStackTrace();
        }
    }
}