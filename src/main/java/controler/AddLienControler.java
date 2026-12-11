package controler;

import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import model.lien.Lien;
import model.Model;
import model.Sujet;
import model.struct.Struct;


public class AddLienControler implements EventHandler<MouseEvent> {
    private Sujet sujet;
    public AddLienControler(Sujet sujet, Struct[] structs, Lien lien) {
        this.sujet = sujet;
    }

    @Override
    public void handle(MouseEvent event) {
        if (sujet instanceof Model){
            Model model = (Model) sujet;
        }
    }
}
