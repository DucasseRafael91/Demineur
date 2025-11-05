package demineur;

public class Demineur {

    public static void main(String[] args) {
        
        int lignes = 6;
        int colonnes = 12;
        char[][] grille = new char[lignes][colonnes];

        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                grille[i][j] = '-';
            }
        }

        afficherGrille(grille);
    }

    // Méthode pour afficher la grille
    public static void afficherGrille(char[][] grille) {
        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[i].length; j++) {
                System.out.print(grille[i][j] + " ");
            }
            System.out.println(); 
        }
    }
}
