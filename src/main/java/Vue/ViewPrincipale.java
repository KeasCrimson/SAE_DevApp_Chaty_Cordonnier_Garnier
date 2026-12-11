package view;

import javafx.scene.layout.BorderPane;

public class VuePrincipale extends BorderPane {


    private VueDiagramme diagramme;


    public VuePrincipale() {
        diagramme = new VueDiagramme();



        this.setCenter(diagramme);

    }


    public VueDiagramme getDiagramme() { return diagramme; }

}