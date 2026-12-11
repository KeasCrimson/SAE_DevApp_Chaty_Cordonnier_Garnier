package model;

import Exceptions.InterfaceInterfaceException;
import model.struct.Struct;

public class Association extends Lien{
    private boolean multiple;

    public Association(Struct o, Struct a, boolean t) throws InterfaceInterfaceException {
        super(o, a);
        this.multiple = t;
    }
}
