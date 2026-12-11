package model.struct;

import java.util.List;

/**
 * Class représentant les constructeur d'une class java
 */
public class Constructeur {
    private String name;
    private List<Param> parameters;

    public Constructeur(String name, List<Param> parameters) {
        this.name = name;
        this.parameters = parameters;
    }
}
