package model;

import model.struct.Struct;

import java.util.ArrayList;

public class Model implements Sujet{

    private ArrayList<Struct> structures;
    private ArrayList<Lien> liens;
    private ArrayList<Observateur> observateurs;

    public Model() {
        this.structures = new ArrayList<Struct>();
        this.liens = new ArrayList<Lien>();
    }

    public void ajouterStructure(Struct struct){
        this.structures.add(struct);
    }

    public void supprimerStructure(Struct struct){
        this.structures.remove(struct);
    }

    public void ajouterLien(Lien l){
        this.liens.add(l);
    }

    public void supprimerLien(Lien l){
        this.liens.remove(l);
    }

    public void modifierLien(Lien l){
        throw new Error("Pas encore implémenté");
    }

    public void modifierStructure(Struct s){
        throw new Error("Pas encore implémenté");
    }

    public void enregistrerObservateur(Observateur o){
        this.observateurs.add(o);
    }

    public void supprimerObservateur(Observateur o){
        this.observateurs.remove(o);
    }

    public void notifierObservateurs(){
        throw new Error("Pas encore implémenté");
    }
}
