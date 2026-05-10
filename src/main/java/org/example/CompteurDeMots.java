package org.example;

import java.util.Scanner;

public class CompteurDeMots {
    public static void main(String[] args) {
        // 1. On prépare le scanner pour lire ce que l'utilisateur tape au clavier
        Scanner clavier = new Scanner(System.in);

        System.out.println("=== Programme de Comptage de Mots ===");
        System.out.println("Veuillez saisir votre texte ci-dessous (puis appuyez sur Entrée) :");

        // 2. Le programme s'arrête et attend la saisie de l'utilisateur
        String saisie = clavier.nextLine();

        // 3. On vérifie si la saisie n'est pas vide
        if (saisie.trim().isEmpty()) {
            System.out.println("Vous n'avez rien tapé. Nombre de mots : 0");
        } else {
            // 4. On découpe la saisie en utilisant l'espace comme délimiteur
            String[] motsTableau = saisie.split("\\s+");

            // 5. On affiche le résultat basé sur la longueur du tableau
            int nombreDeMots = motsTableau.length;
            System.out.println("\nRésultat :");
            System.out.println("Vous avez saisi " + nombreDeMots + " mot(s).");
        }

        clavier.close();
    }
}