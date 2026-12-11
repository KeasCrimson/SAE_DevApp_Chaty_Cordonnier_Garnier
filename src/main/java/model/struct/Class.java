package model.struct;

import java.util.ArrayList;
import java.util.List;

/**
 * Class représentant l'ensemble des différentes structures de données en java
 */
public class Class extends Struct{
    private boolean isAbstract;
    private List<Attribute> attributes;


    public Class(String name, boolean isAbstract) {
        super(name);
        this.isAbstract = isAbstract;
        this.attributes = new ArrayList<>();
    }

    public void addAttribute(Attribute attribute) {
        this.attributes.add(attribute);
    }

    public void supprAttribute(Attribute attribute) {
        this.attributes.remove(attribute);
    }
}
