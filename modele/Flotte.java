package modele;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Flotte {
    private Bateau[] bateaux = new Bateau[5];
    private int nbBateaux = 0;
    private List<Position> tirs = new ArrayList<>();
    private Random random = new Random();

    public void ajouterBateau(Bateau b) {
        if (nbBateaux < 5) {
            bateaux[nbBateaux] = b;
            nbBateaux++;
        }
    }

    public Bateau getBateau(int index) {
        return (index >= 0 && index < nbBateaux) ? bateaux[index] : null;
    }

    public int nbBateaux() {
        return nbBateaux;
    }

    public void initialiser() {
        placerBateauxAleatoirement();
    }

    public void placerBateauxAleatoirement() {
        for (int type = 0; type < 5; type++) {
            Bateau b;
            // On recommence tant que le bateau sort de la grille ou en chevauche un autre
            do {
                b = creerBateau(type, random.nextInt(10), random.nextInt(10), random.nextBoolean());
            } while (!estDansGrille(b) || chevaucheAutreBateau(b));
            ajouterBateau(b);
        }
    }

    private Bateau creerBateau(int type, int x, int y, boolean horizontal) {
        switch (type) {
            case 0: return new LanceTorpilleur(x, y, horizontal);
            case 1: return new ContreTorpilleur(x, y, horizontal);
            case 2: return new SousMarin(x, y, horizontal);
            case 3: return new Cuirasse(x, y, horizontal);
            default: return new PorteAvion(x, y, horizontal);
        }
    }

    private boolean estDansGrille(Bateau b) {
        for (Position p : b.getPositions()) {
            if (p.getX() >= 10 || p.getY() >= 10) {
                return false;
            }
        }
        return true;
    }

    private boolean chevaucheAutreBateau(Bateau nouveau) {
        for (Position p : nouveau.getPositions()) {
            for (int i = 0; i < nbBateaux; i++) {
                if (bateaux[i].contientPosition(p.getX(), p.getY())) {
                    return true;
                }
            }
        }
        return false;
    }

    // Un seul tir : retourne 0 (à l'eau), 1 (touché) ou 2 (coulé)
    public int salve(int x, int y) {
        Position tir = new Position(x, y);
        tirs.add(tir);

        for (int i = 0; i < nbBateaux; i++) {
            if (bateaux[i].toucherPosition(x, y)) {
                tir.toucher();
                return bateaux[i].estCoule() ? 2 : 1;
            }
        }
        return 0;
    }

    public void dessinerFlotte(Graphics g, int tailleCase) {
        for (int i = 0; i < nbBateaux; i++) {
            bateaux[i].dessiner(g, tailleCase);
        }
    }

    public void dessinerTirs(Graphics g, int tailleCase) {
        for (Position tir : tirs) {
            int x = tir.getX() * tailleCase;
            int y = tir.getY() * tailleCase;

            if (tir.estTouche()) {
                // noir : visible aussi sur le porte-avion rouge
                g.setColor(Color.BLACK);
                g.drawLine(x, y, x + tailleCase, y + tailleCase);
                g.drawLine(x + tailleCase, y, x, y + tailleCase);
            } else {
                g.setColor(Color.BLUE);
                g.drawOval(x + tailleCase / 4, y + tailleCase / 4, tailleCase / 2, tailleCase / 2);
            }
        }
    }

    public boolean estDetruite() {
        for (int i = 0; i < nbBateaux; i++) {
            if (!bateaux[i].estCoule()) {
                return false;
            }
        }
        return true;
    }

    public List<Position> getTirs() {
        return tirs;
    }
}