package modele;

import java.awt.Color;

public class PorteAvion extends Bateau {
    public PorteAvion(int x, int y, boolean horizontal) {
        super(5, x, y, horizontal);
        this.maCouleur = Color.RED;
    }
}