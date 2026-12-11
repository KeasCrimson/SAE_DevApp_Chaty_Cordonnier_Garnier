package model.struct;

/**
 * Class représentant la taille de la fenêtre d'une struct ainsi que sa position
 */
public class Format {
    private double x;
    private double y;
    private double w;
    private double h;

    public Format(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    public Format() {
        this.x = 50;
        this.y = 50;
        this.w = 50;
        this.h = 50;
    }

    /**
     * Méthode pour déplacer l'affichage d'une struct à une position
     * @param x
     * @param y
     */
    public void moveTo(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Méthode pour changer la taille d'une struct
     * @param w
     * @param h
     */
    public void growTo(double w, double h) {
        this.w = w;
        this.h = h;
    }
}
