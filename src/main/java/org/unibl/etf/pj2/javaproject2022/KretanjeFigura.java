package org.unibl.etf.pj2.javaproject2022;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import org.unibl.etf.pj2.javaproject2022.figure.Figura;

import static org.unibl.etf.pj2.javaproject2022.PocetnaController.createGridPane;

public class KretanjeFigura {

    @FXML
    private BorderPane borderPane;

    @FXML
    private Label imeFigure;

    private StackPane fieldMatrix[][];

    private Figura odabranaFigura;
    int matrixDimension;

    @FXML
    public void initialize()
    {
        matrixDimension = HelloApplication.gameControl.getVelicinaMatriceInt();
        fieldMatrix = new StackPane[matrixDimension][matrixDimension];
        GridPane gridPane = createGridPane(matrixDimension, fieldMatrix);
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setStyle("-fx-background-color: BLACK");
        gridPane.setMaxWidth(400);
        gridPane.setMaxHeight(400);
        gridPane.setHgap(2);
        gridPane.setVgap(2);
        borderPane.setCenter(gridPane);
        postaviPutanju();
    }
    public KretanjeFigura(Figura figura) { this.odabranaFigura=figura;}

    public void postaviPutanju()
    {
        imeFigure.setText(odabranaFigura.getIme());
        for(int i=0;i<matrixDimension;i++)
            for(int j=0;j<matrixDimension;j++)
            {
                Integer trenutnoPolje = i*matrixDimension+j+1;
                if(odabranaFigura.getPredjenaPutanja().contains(trenutnoPolje.toString()))
                    fieldMatrix[i][j].setStyle("-fx-background-color: " + odabranaFigura.bojaFigure());
            }
    }
}

