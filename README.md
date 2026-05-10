# Exercice 3 : Compteur de Mots en Java

## Description
Ce projet est un utilitaire Java conçu pour lire un fichier texte volumineux et calculer automatiquement le nombre total de mots qu'il contient. Il utilise la classe `Scanner` pour parcourir le document ligne par ligne.

## Fonctionnalités
- **Lecture de fichier :** Utilisation de `java.io.File` et `java.util.Scanner`.
- **Analyse de texte :** Découpage des lignes en tableaux de chaînes de caractères via l'expression régulière `\\s+` (qui gère les espaces multiples et tabulations).
- **Algorithme de comptage :** Addition cumulative de la longueur des tableaux générés pour chaque ligne.
- **Gestion d'erreurs :** Traitement des exceptions si le fichier source est manquant.

## Structure du Projet
- `CompteurDeMots.java` : Le code source principal contenant la logique de comptage.
- `texte.txt` : Le fichier source utilisé pour les tests (doit être placé à la racine du projet).

## Installation et Exécution

1. **Clonage du dépôt :**
   ```bash
   git clone [https://github.com/soungalochrys69-dot/Exo-de-comptage.git](https://github.com/soungalochrys69-dot/Exo-de-comptage.git)
