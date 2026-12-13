package vue;

import java.awt.*;
import javax.swing.*;

public class Fenetre extends JFrame {
    private PanneauInformation information;
    private PanneauGrille grilleJoueur;
    private PanneauGrille grilleOrdinateur;
    
    public Fenetre(String titre) {
        super(titre);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        information = new PanneauInformation(this);
        grilleJoueur = new PanneauGrille(this, false);
        grilleOrdinateur = new PanneauGrille(this, true);
        
        JPanel panneauJoueur = new JPanel(new BorderLayout());
        panneauJoueur.add(new JLabel("Votre grille", SwingConstants.CENTER), BorderLayout.NORTH);
        panneauJoueur.add(grilleJoueur, BorderLayout.CENTER);
        
        JPanel panneauOrdinateur = new JPanel(new BorderLayout());
        panneauOrdinateur.add(new JLabel("Grille de l'ordinateur", SwingConstants.CENTER), BorderLayout.NORTH);
        panneauOrdinateur.add(grilleOrdinateur, BorderLayout.CENTER);
        
        JPanel panneauGrilles = new JPanel(new GridLayout(1, 2, 10, 10));
        panneauGrilles.add(panneauJoueur);
        panneauGrilles.add(panneauOrdinateur);
        panneauGrilles.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        add(information, BorderLayout.NORTH);
        add(panneauGrilles, BorderLayout.CENTER);
        
        pack();
        setLocationRelativeTo(null); 
        setVisible(true);
    }
    
    public PanneauGrille getGrilleJoueur() {
        return grilleJoueur;
    }
    
    public PanneauGrille getGrilleOrdinateur() {
        return grilleOrdinateur;
    }
    
    public PanneauInformation getInformation() {
        return information;
    }
    
    public void afficherMessage(String texte) {
        information.afficherMessage(texte);
    }
    
    public boolean finPartie() {
        return grilleJoueur.getFlotte().estDetruite() || 
               grilleOrdinateur.getFlotte().estDetruite();
    }
}
