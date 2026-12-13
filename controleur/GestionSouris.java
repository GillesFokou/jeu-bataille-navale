package controleur;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import modele.Flotte;
import vue.PanneauGrille;

public class GestionSouris extends MouseAdapter {
    private PanneauGrille monPanneau;

    public GestionSouris(PanneauGrille panneau) {
        this.monPanneau = panneau;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (monPanneau.getFenetre().finPartie()) {
            return;
        }

        int x = e.getX() / 30;
        int y = e.getY() / 30;
        if (x >= 10 || y >= 10) {
            return;
        }

        if (monPanneau.dejaTire(x, y)) {
            monPanneau.getFenetre().afficherMessage("Vous avez déjà tiré sur cette case !");
            return;
        }

        Flotte flotteOrdi = monPanneau.getFlotte();
        String[] resultats = {"à l'eau", "touché !", "touché coulé !"};
        String message = "Vous : (" + x + "," + y + ") " + resultats[flotteOrdi.salve(x, y)];
        monPanneau.repaint();

        if (flotteOrdi.estDetruite()) {
            monPanneau.getFenetre().afficherMessage("Vous avez gagné !");
        } else {
            monPanneau.getFenetre().getGrilleJoueur().jouerAutomatiquement(message);
        }
    }
}