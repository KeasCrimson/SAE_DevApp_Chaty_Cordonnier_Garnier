package model.lien;
import Exceptions.InterfaceInterfaceException;
import model.struct.Interface;
import model.struct.Struct;
/**
 * Class représentant les liaisons entre les structures de données
 */
public abstract class Lien{
    private Struct origine;
    private Struct arrivee;

    public Lien(Struct o, Struct a) throws InterfaceInterfaceException{
        if (o instanceof Interface) {
            throw new InterfaceInterfaceException();
        }
        this.origine = o;
        this.arrivee = a;
    }

    public Struct getOrigine(){
        return this.origine;
    }

    public Struct getArrivee(){
        return this.arrivee;
    }
}
