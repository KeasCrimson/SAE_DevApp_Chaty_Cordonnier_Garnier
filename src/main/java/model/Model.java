package model;

import model.lien.Lien;
import model.struct.Struct;
import view.Observateur;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Model implements Sujet{
    private ArrayList<Struct> structures;
    private ArrayList<Lien> liens;
    private ArrayList<Observateur> observateurs;
    private Map<ListMenu, Boolean> listDisplayedMenu;

    public Model() {
        this.observateurs = new ArrayList<>();
        this.structures = new ArrayList<Struct>();
        this.liens = new ArrayList<Lien>();
        this.listDisplayedMenu = new HashMap<ListMenu, Boolean>();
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
        observateurs.forEach(Observateur::actualiser);
    }

    public void displayChooseStruct(){
        listDisplayedMenu.put(ListMenu.ADDSTRUCTURE, !listDisplayedMenu.get(ListMenu.ADDSTRUCTURE));
        notifierObservateurs();
    }

    public Map<ListMenu, Boolean> getListDisplayedMenu() {
        return listDisplayedMenu;
    }

    public List<Struct> getStructures() {
        return structures;
    }
}
