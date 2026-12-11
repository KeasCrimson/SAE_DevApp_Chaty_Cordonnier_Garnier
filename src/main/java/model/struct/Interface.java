package model.struct;

import java.util.ArrayList;
import java.util.List;

/**
 * Class représentant les interface en java
 */
public class Interface extends Struct{
    private List<Attribute> attributes;

    public Interface(String name) {
        super(name);
        this.attributes = new ArrayList<>();
        this.methodes = new ArrayList<>();
    }

    /**
     * Méthode pour ajouter un attribut à l'interface
     * @param attribute
     */
    public void addAttribute(Attribute attribute) {
        this.attributes.add(attribute);
    }

    /**
     * Méthode pour supprimer un attribut à l'interface
     * @param attribute
     */
    public void supprAttribute(Attribute attribute) {
        this.attributes.remove(attribute);
    }
}
