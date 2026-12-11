package model.struct;

public class Attribute {
    protected String name;
    protected String type;
    protected boolean isStatic;

    public Attribute(String name, String type, boolean isStatic) {
        this.name = name;
        this.type = type;
        this.isStatic = isStatic;
    }
}
