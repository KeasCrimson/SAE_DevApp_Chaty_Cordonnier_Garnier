package controler;

import Exceptions.InterfaceInterfaceException;
import javafx.event.EventHandler;
import javafx.scene.control.ComboBox;
import javafx.scene.input.MouseEvent;
import model.lien.Association;
import model.lien.Heritage;
import model.lien.Implementation;
import model.lien.Lien;
import model.Model;
import model.Sujet;
import model.struct.Struct;


public class AddLienControler implements EventHandler<MouseEvent> {
    private Sujet sujet;

    private ComboBox<String> listStructStart;
    private ComboBox<String> listStructEnd;
    private ComboBox<String> listTypeLien;

    public AddLienControler(Sujet sujet, ComboBox<String> listStructStart, ComboBox<String> listStructEnd, ComboBox<String> listTypeLien) {
        this.sujet = sujet;
        this.listStructStart = listStructStart;
        this.listStructEnd = listStructEnd;
        this.listTypeLien = listTypeLien;
    }

    @Override
    public void handle(MouseEvent event) {
        if (sujet instanceof Model){
            try {
                Model model = (Model) sujet;
                String typeLien = listTypeLien.getValue();
                Struct structStart = model.getStructure(listStructStart.getValue());
                Struct structEnd = model.getStructure(listStructEnd.getValue());
                System.out.println(typeLien);
                Lien l = switch (typeLien){
                    case "Implements" -> new Implementation(structStart, structEnd);
                    case "Extends" -> new Heritage(structStart, structEnd);
                    case "Possède" -> new Association("", structStart, structEnd, true);
                    default -> null;
                };
                model.ajouterLien(l);
                System.out.println("Lien ajouté");
            }catch (InterfaceInterfaceException e){
                throw new RuntimeException(e);
            }

        }
    }
}
