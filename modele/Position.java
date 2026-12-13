package modele;

public class Position {
    private int x;
    private int y;
    private boolean touche;
    
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
        this.touche = false;
    }
    public void toucher() {
        this.touche = true;
    }
    public boolean estTouche() {
        return touche;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}
