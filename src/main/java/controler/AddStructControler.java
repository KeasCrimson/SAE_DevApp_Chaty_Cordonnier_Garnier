package controler;

import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import model.*;
import model.struct.Methode;
import model.struct.Struct;

public class AddStructControler implements EventHandler<MouseEvent> {
    private Sujet sujet;

    public AddStructControler(Sujet sujet) {
        this.sujet = sujet;
    }

    @Override
    public void handle(MouseEvent event) {
        if (this.sujet instanceof Model) {
            Model model = (Model) this.sujet;
            model.toggleDisplayChooseStruct();
        }
    }
}
