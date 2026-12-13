package modele;

import java.awt.Color;

public class LanceTorpilleur extends Bateau {
    public LanceTorpilleur(int x, int y, boolean horizontal) {
        super(2, x, y, horizontal);
        this.maCouleur = Color.BLUE;
    }
}