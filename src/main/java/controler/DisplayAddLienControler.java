package controler;

import Exceptions.InterfaceInterfaceException;
import javafx.event.EventHandler;
import javafx.scene.control.ComboBox;
import javafx.scene.input.MouseEvent;
import model.Model;
import model.Sujet;
import model.lien.Association;
import model.lien.Heritage;
import model.lien.Implementation;
import model.lien.Lien;
import model.struct.Struct;

public class DisplayAddLienControler implements EventHandler<MouseEvent> {
    private Sujet sujet;

    public DisplayAddLienControler(Sujet sujet) {
        this.sujet = sujet;
    }

    @Override
    public void handle(MouseEvent event) {
        if (sujet instanceof Model){
            Model model = (Model) sujet;
            model.toggleDisplayAddLien();
        }
    }

}
