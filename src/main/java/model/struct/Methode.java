package model.struct;

/**
 * Class représentant les méthode des différentes structures de données en java
 */
public class Methode {
    private String name;
    private String returnType;
    private boolean isAbstract;
    private State state;
    private MethodeType type;

    public Methode(String name, String returnType, boolean isAbstract, State state, MethodeType type) {
        this.name = name;
        this.returnType = returnType;
        this.isAbstract = isAbstract;
        this.state = state;
        this.type = type;
    }
}
