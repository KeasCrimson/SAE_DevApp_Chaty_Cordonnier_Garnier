package model.struct;

import java.util.ArrayList;
import java.util.List;

public class Enum extends Struct{
    private List<String> elements;

    public Enum(String name) {
        super(name);
        this.elements = new ArrayList<>();
        this.methodes = new ArrayList<>();
    }

    public void addElement(String element) {
        this.elements.add(element);
    }

    public void supprElement(String element) {
        this.elements.remove(element);
    }
}
