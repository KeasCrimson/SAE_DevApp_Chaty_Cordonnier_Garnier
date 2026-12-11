package model.struct;

import java.util.ArrayList;
import java.util.List;

/**
 * Class représentant les Enum en java
 */
public class Enum extends Struct{
    private List<String> elements;

    public Enum(String name) {
        super(name);
        this.elements = new ArrayList<>();
        this.methodes = new ArrayList<>();
    }

    /**
     * Cette méthode permet d'ajoute un élément de l'enum
     * @param element
     */
    public void addElement(String element) {
        this.elements.add(element);
    }

    /**
     * Cette méthode permet de supprimer un élément de l'enum
     * @param element
     */
    public void supprElement(String element) {
        this.elements.remove(element);
    }
}
