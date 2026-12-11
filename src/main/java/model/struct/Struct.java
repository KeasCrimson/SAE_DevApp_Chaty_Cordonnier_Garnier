package model.struct;

import java.util.ArrayList;
import java.util.List;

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

    public void addMethode(Methode methode) {
        this.methodes.add(methode);
    }

    public void supprMethode(Methode methode) {
        this.methodes.remove(methode);
    }
}
