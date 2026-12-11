package model.struct;

/**
 * Class représentant les attribut d'une class
 */
public class Attribute {
    protected String name;
    protected String type;
    protected boolean isStatic;
    protected State state;

    public Attribute(String name, String type, boolean isStatic, State state) {
        this.name = name;
        this.type = type;
        this.isStatic = isStatic;
        this.state = state;
    }
}
