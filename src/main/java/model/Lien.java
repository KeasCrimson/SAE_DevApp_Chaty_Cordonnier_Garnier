package model;

import model.struct.Struct;

/**
 * Class représentant les liaisons entre les structures de données
 */
public class Lien {
    private LienType type;
    private Struct[] structs;

    public  Lien(LienType type, Struct depart, Struct arrive) {
        this.type = type;
        structs = new Struct[2];
        structs[0] = depart;
        structs[1] = arrive;
    }
}
