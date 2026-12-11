package view;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import model.ListMenu;
import model.Model;

import java.util.ArrayList;
import java.util.List;

public class MenuAddStructView extends VBox implements Observateur{

    private Model model;

    private MenuAddStructView diagramme;
    private List<Button> buttons;


    public MenuAddStructView(Model model) {
        this.model = model;
        this.buttons = List.of(
                new Button("Class"),
                new Button("Enum"),
                new Button("Interface")
        );
        this.getChildren().addAll(this.buttons);
        model.getListDisplayedMenu().put(ListMenu.ADD_STRUCTURE, false);
        this.setOpacity(0);
    }

    @Override
    public void actualiser() {
        System.out.println(ListMenu.ADD_STRUCTURE + " : " + model.getListDisplayedMenu().get(ListMenu.ADD_STRUCTURE));

        this.setOpacity(this.model.getListDisplayedMenu().get(ListMenu.ADD_STRUCTURE) ? 1 : 0);
    }
}