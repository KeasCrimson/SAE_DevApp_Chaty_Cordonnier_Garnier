package model.struct;

import java.util.ArrayList;
import java.util.List;

/**
 * Class représentant les structures de données en java
 */
public abstract class Struct {
    protected String name;
    protected boolean isDisplayed;
    protected Format format;
    protected List<Methode> methodes;

    public Struct(String name) {
        this.name = name;
        this.isDisplayed = true;
        this.format = new Format();
        this.methodes = new ArrayList<Methode>();
    }

    /**
     * Méthode pour ajouter une méthode à la structure
     * @param methode
     */
    public void addMethode(Methode methode) {
        this.methodes.add(methode);
    }

    /**
     * Méthode pour supprimer une méthode de la structure
     * @param methode
     */
    public void supprMethode(Methode methode) {
        this.methodes.remove(methode);
    }

    public String getName() {
        return name;
    }
}
