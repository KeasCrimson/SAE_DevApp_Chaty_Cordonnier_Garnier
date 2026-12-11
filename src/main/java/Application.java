import controler.AddStructControler;
import controler.DisplayAddLienControler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Model;
import model.struct.Class;
import view.MenuAddLienView;
import view.MenuAddStructView;
import view.Observateur;

import java.io.IOException;

public class Application extends javafx.application.Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Model
        Model model = new Model();

        // View
        MenuAddStructView addStructView = new MenuAddStructView(model);
        MenuAddLienView addLienView = new MenuAddLienView(model);

        // Controler
        AddStructControler addStructControler = new AddStructControler(model);
        DisplayAddLienControler addLienControler = new DisplayAddLienControler(model);
        Button buttonAddStruct = new Button("Ajouter une Structure");
        Button buttonAddLien = new Button("Ajouter un lien");

        // Ajout au model
        model.enregistrerObservateur(addStructView);
        model.enregistrerObservateur(addLienView);

        model.ajouterStructure(new Class("Test", false));
        model.ajouterStructure(new Class("Test 2", false));

        HBox root = new HBox( new VBox(buttonAddStruct, addStructView), new VBox(buttonAddLien, addLienView));
        buttonAddStruct.setOnMouseClicked(addStructControler);
        buttonAddLien.setOnMouseClicked(addLienControler);



        Scene scene = new Scene(new Pane(root), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
