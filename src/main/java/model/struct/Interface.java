package model.struct;

import java.util.ArrayList;
import java.util.List;

public class Interface extends Struct{
    private List<Attribute> attributes;

    public Interface(String name) {
        super(name);
        this.attributes = new ArrayList<>();
        this.methodes = new ArrayList<>();
    }

    public void addAttribute(Attribute attribute) {
        this.attributes.add(attribute);
    }

    public void supprAttribute(Attribute attribute) {
        this.attributes.remove(attribute);
    }
}
