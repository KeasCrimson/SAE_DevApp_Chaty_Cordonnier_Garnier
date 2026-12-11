package view;

import javafx.collections.FXCollections;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;
import model.ListMenu;
import model.Model;

import java.util.ArrayList;
import java.util.List;

public class MenuAddLienView extends VBox implements Observateur{

    private Model model;

    private MenuAddLienView diagramme;
    private ComboBox<String> listStructStart;
    private ComboBox<String> listTypeLien;
    private ComboBox<String> listStructEnd;


    public MenuAddLienView(Model model) {
        this.model = model;

        // Liste des nom de struct
        List<String> listStruct = new ArrayList<>();
        // Liste des type de liens
        List<String> listLien = List.of("Implements", "Extends", "Possède");

        // ComboBox
        model.getStructures().forEach(struct -> {
            listStruct.add(struct.getName());
        });
        this.listStructStart = new ComboBox<>(FXCollections.observableArrayList(listStruct));
        this.listStructEnd = new ComboBox<>(FXCollections.observableArrayList(listStruct));
        this.listTypeLien = new ComboBox<>(FXCollections.observableArrayList(listLien));

        this.getChildren().addAll(listStructStart, listTypeLien, listStructEnd);
        model.getListDisplayedMenu().put(ListMenu.ADDSTRUCTURE, false);
        this.setOpacity(1);
    }

    @Override
    public void actualiser() {
        System.out.println(ListMenu.ADDSTRUCTURE + " : " + model.getListDisplayedMenu().get(ListMenu.ADDSTRUCTURE));
        
        this.setOpacity(this.model.getListDisplayedMenu().get(ListMenu.ADDSTRUCTURE) ? 1 : 0);
    }
}