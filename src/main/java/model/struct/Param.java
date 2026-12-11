package model.struct;

/**
 * Class représentant les paramètres des méthodes en java.
 * Elles héritent directement d'attribute car elles ont énormément de similitude
 */
public class Param extends Attribute{

    public Param(String name, String type) {
        super(name, type, false, State.PUBLIC);
    }
}
