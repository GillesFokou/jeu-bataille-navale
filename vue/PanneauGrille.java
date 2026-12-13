package vue;

import java.awt.*;
import java.util.Random;
import javax.swing.*;
import modele.Flotte;
import modele.Position;

public class PanneauGrille extends JPanel {
    private Fenetre maFenetre;
    private Flotte flotte = new Flotte();
    private Random generateur = new Random();
    private boolean grilleOrdinateur;
    private static final int TAILLE_CASE = 30;

    public PanneauGrille(Fenetre fenetre, boolean grilleOrdinateur) {
        this.maFenetre = fenetre;
        this.grilleOrdinateur = grilleOrdinateur;
        flotte.initialiser();
        setPreferredSize(new Dimension(10 * TAILLE_CASE + 1, 10 * TAILLE_CASE + 1));
    }

    public Fenetre getFenetre() {
        return maFenetre;
    }

    public Flotte getFlotte() {
        return flotte;
    }

    // Appelée sur la grille du joueur : l'ordinateur tire une fois dessus
    public void jouerAutomatiquement(String messageJoueur) {
        String[] resultats = {"à l'eau", "touché", "coulé"};
        int x, y;
        do {
            x = generateur.nextInt(10);
            y = generateur.nextInt(10);
        } while (dejaTire(x, y));

        String message = messageJoueur + " | Ordinateur : (" + x + "," + y + ") "
                + resultats[flotte.salve(x, y)];

        if (flotte.estDetruite()) {
            message = "L'ordinateur a gagné !";
        }
        maFenetre.afficherMessage(message);
        repaint();
    }

    public boolean dejaTire(int x, int y) {
        for (Position p : flotte.getTirs()) {
            if (p.getX() == x && p.getY() == y) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!grilleOrdinateur) {
            flotte.dessinerFlotte(g, TAILLE_CASE);
        }

        g.setColor(Color.BLACK);
        for (int i = 0; i <= 10; i++) {
            g.drawLine(0, i * TAILLE_CASE, 10 * TAILLE_CASE, i * TAILLE_CASE);
            g.drawLine(i * TAILLE_CASE, 0, i * TAILLE_CASE, 10 * TAILLE_CASE);
        }

        flotte.dessinerTirs(g, TAILLE_CASE);
    }
}