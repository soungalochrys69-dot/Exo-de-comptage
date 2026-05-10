package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Exercice : Programme de comptage de mots dans un fichier.
 * Ce programme lit un fichier volumineux et calcule le nombre total de mots.
 */
public class compteurs{

    public static void main(String[] args) {
        // Chemin vers le fichier à lire (assure-toi que le fichier existe)
        File file = new File("texte.txt");
        int totalmots = 0;

        try {
            // Utilisation du File Scanner pour lire le contenu du fichier
            Scanner fileScanner = new Scanner(file);

            // Boucle qui lit chaque ligne tant qu'il y en a une
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();

                // On sépare la ligne en utilisant l'espace comme délimiteur
                // Le "\\s+" permet de gérer les espaces multiples
                String[] mots = line.split("\\s+");

                // On vérifie que la ligne n'est pas vide avant de compter
                if (!line.trim().isEmpty()) {
                    // Addition du nombre de mots de la ligne au total
                    totalmots += mots.length;
                }
            }

            // Affichage du résultat final
            System.out.println("Le nombre total de mots dans le fichier est : " + totalmots);

            // Fermeture du scanner
            fileScanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Erreur : Le fichier '" + file.getName() + "' est introuvable.");
            System.out.println("Vérifiez qu'un fichier nommé 'texte.txt' est présent à la racine du projet.");
        }
    }
}
