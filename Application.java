import controleur.GestionSouris;
import vue.Fenetre;

public class Application {
    public static void main(String[] args) {
        Fenetre fenetre = new Fenetre("Bataille Navale");

        GestionSouris gestionnaire = new GestionSouris(fenetre.getGrilleOrdinateur());
        fenetre.getGrilleOrdinateur().addMouseListener(gestionnaire);

        fenetre.afficherMessage("Cliquez sur la grille de l'ordinateur pour jouer : un tir chacun, à tour de rôle.");
    }
}