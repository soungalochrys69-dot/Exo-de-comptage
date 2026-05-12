package org.example;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CompteurDeMots {
    public static void main(String[] args) {
        // Chemin vers le fichier à analyser
        String fileName = "texte.txt";
        int totalWords = 0;

        try {
            // Initialisation du Scanner pour lire le fichier
            File file = new File(fileName);
            Scanner fileScanner = new Scanner(file);

            // Boucle de lecture ligne par ligne
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();

                // On évite de compter des lignes vides comme ayant un mot
                if (!line.trim().isEmpty()) {
                    // Séparation de la chaîne par l'espace
                    String[] words = line.trim().split("\\s+");

                    // Ajout du nombre de mots de la ligne au total
                    totalWords += words.length;
                }
            }

            // Fermeture du scanner
            fileScanner.close();

            // Affichage du résultat final
            System.out.println("Nombre total de mots dans le fichier : " + totalWords);

        } catch (FileNotFoundException e) {
            System.err.println("Erreur : Le fichier '" + fileName + "' est introuvable.");
        }
    }
}