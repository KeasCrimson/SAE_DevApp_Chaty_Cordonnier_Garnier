package model.lien;

import Exceptions.InterfaceInterfaceException;
import model.struct.Struct;

public class Association extends Lien {
    private boolean multiple;
    private String name;

    public Association(String name, Struct o, Struct a, boolean t) throws InterfaceInterfaceException {
        super(o, a);
        this.multiple = t;
    }
}
