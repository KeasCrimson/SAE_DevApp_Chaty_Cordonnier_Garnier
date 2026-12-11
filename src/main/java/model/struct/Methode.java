package model.struct;

public class Methode {
    private String name;
    private String returnType;
    private boolean isAbstract;

    public Methode(String name, String returnType, boolean isAbstract) {
        this.name = name;
        this.returnType = returnType;
        this.isAbstract = isAbstract;
    }
}
