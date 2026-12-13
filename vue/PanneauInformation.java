package vue;

import java.awt.*;
import javax.swing.*;

public class PanneauInformation extends JPanel {
    private Fenetre maFenetre;
    private JLabel titre;
    private JLabel message;
    
    public PanneauInformation(Fenetre fenetre) {
        this.maFenetre = fenetre;
        
        setLayout(new BorderLayout());
        
        titre = new JLabel("Bataille Navale", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 24));
        
        message = new JLabel("Cliquez sur la grille de l'ordinateur pour jouer", SwingConstants.CENTER);
        message.setFont(new Font("Arial", Font.PLAIN, 14));
        
        add(titre, BorderLayout.NORTH);
        add(message, BorderLayout.CENTER);
        
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }
    
    public Fenetre getFenetre() {
        return maFenetre;
    }
    
    public void afficherMessage(String texte) {
        message.setText(texte);
    }
}
