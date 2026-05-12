import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CompteurMots {

    public static void main(String[] args) {

        String fileName = "test.txt";
        int totalWords = 0;

        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader(fileName));

            String line;

            // Lecture du fichier ligne par ligne
            while ((line = reader.readLine()) != null) {

                // Supprimer les espaces inutiles
                line = line.trim();

                // Vérifier si la ligne n'est pas vide
                if (!line.isEmpty()) {

                    // Séparer les mots avec les espaces
                    String[] words = line.split("\\s+");

                    // Ajouter le nombre de mots
                    totalWords += words.length;
                }
            }

            reader.close();

            System.out.println("Nombre total de mots : " + totalWords);

        } catch (IOException e) {

            System.out.println("Erreur lors de la lecture du fichier.");
        }
    }
}