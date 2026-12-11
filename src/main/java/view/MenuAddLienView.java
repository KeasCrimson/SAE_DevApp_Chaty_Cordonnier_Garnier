package view;

import controler.AddLienControler;
import javafx.collections.FXCollections;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;
import model.ListMenu;
import model.Model;
import model.struct.Struct;

import java.util.ArrayList;
import java.util.List;

public class MenuAddLienView extends VBox implements Observateur{

    private Model model;

    private ComboBox<String> listStructStart;
    private ComboBox<String> listTypeLien;
    private ComboBox<String> listStructEnd;

    List<String> listStruct;


    public MenuAddLienView(Model model) {
        this.model = model;

        // Liste des nom de struct
        this.listStruct = new ArrayList<>();
        // Liste des type de liens
        List<String> listLien = List.of("Implements", "Extends", "Possède");

        // ComboBox
        this.listStructStart = new ComboBox<>();
        this.listStructEnd = new ComboBox<>();
        this.listTypeLien = new ComboBox<>();
        listTypeLien.getItems().addAll(listLien);

        updateValues();

        // Bouton de création
        System.out.println(listTypeLien.getValue());
        AddLienControler lienControler = new AddLienControler(model, listStructStart, listStructEnd, listTypeLien);
        Button buttonAddLien = new Button("Add Lien");
        buttonAddLien.setOnMouseClicked(lienControler);


        this.getChildren().addAll(listStructStart, listTypeLien, listStructEnd, buttonAddLien);
        model.getListDisplayedMenu().put(ListMenu.ADD_LIEN, false);
        this.setOpacity(0);
    }

    @Override
    public void actualiser() {
        System.out.println(ListMenu.ADD_LIEN + " : " + model.getListDisplayedMenu().get(ListMenu.ADD_LIEN));
        updateValues();
        this.setOpacity(this.model.getListDisplayedMenu().get(ListMenu.ADD_LIEN) ? 1 : 0);
    }

    private void updateValues(){
        listStruct.clear();
        model.getStructures().forEach(struct -> {
            listStruct.add(struct.getName());
        });

        listStructStart.getItems().clear();
        listStructStart.getItems().addAll(listStruct);

        listStructEnd.getItems().clear();
        listStructEnd.getItems().addAll(listStruct);
    }
}