package modele;

import java.awt.Color;
import java.awt.Graphics;

public abstract class Bateau implements Dessinable {
    protected Color maCouleur = Color.BLACK;
    protected Position[] positions;
    
    public Bateau(int taille, int x, int y, boolean horizontal) {
        positions = new Position[taille];
        
        if (horizontal) {
            for (int i = 0; i < taille; i++) {
                positions[i] = new Position(x + i, y);
            }
        } else {
            for (int i = 0; i < taille; i++) {
                positions[i] = new Position(x, y + i);
            }
        }
    }
    
    public void avancer(int dx, int dy) {
    
    }
    
    public int nbCasesTouchees() {
        int count = 0;
        for (Position p : positions) {
            if (p.estTouche()) {
                count++;
            }
        }
        return count;
    }
    
    public boolean estCoule() {
        return nbCasesTouchees() == positions.length;
    }
    
    public Position[] getPositions() {
        return positions;
    }
    
    @Override
    public void dessiner(Graphics g, int tailleCase) {
        if (estCoule()) {
            g.setColor(Color.GRAY);
        } else {
            g.setColor(maCouleur);
        }
        
        for (Position p : positions) {
            int x = p.getX() * tailleCase;
            int y = p.getY() * tailleCase;
            
            g.fillRect(x, y, tailleCase, tailleCase);
            
            g.setColor(Color.BLACK);
            g.drawRect(x, y, tailleCase, tailleCase);
            
            if (p.estTouche()) {
                g.setColor(Color.RED);
                g.drawLine(x, y, x + tailleCase, y + tailleCase);
                g.drawLine(x + tailleCase, y, x, y + tailleCase);
            }
            
            if (estCoule()) {
                g.setColor(Color.GRAY);
            } else {
                g.setColor(maCouleur);
            }
        }
    }
    
    public boolean contientPosition(int x, int y) {
        for (Position p : positions) {
            if (p.getX() == x && p.getY() == y) {
                return true;
            }
        }
        return false;
    }
    
    public boolean toucherPosition(int x, int y) {
        for (Position p : positions) {
            if (p.getX() == x && p.getY() == y) {
                p.toucher();
                return true;
            }
        }
        return false;
    }
}