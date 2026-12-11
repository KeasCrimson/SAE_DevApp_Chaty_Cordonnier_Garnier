import controler.AddStructControler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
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
        MenuAddStructView obs = new MenuAddStructView(model);

        // Controler
        AddStructControler contr = new AddStructControler(model);
        Button but = new Button("Ajouter une Structure");

        // Ajout au model
        model.enregistrerObservateur(obs);

        model.ajouterStructure(new Class("Test", false));

        MenuAddLienView menu2 = new  MenuAddLienView(model);
        VBox root = new VBox(but, obs, menu2);
        but.setOnMouseClicked(contr);


        Scene scene = new Scene(new Pane(root), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
