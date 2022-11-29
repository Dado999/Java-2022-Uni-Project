package org.unibl.etf.pj2.javaproject2022;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    static PodesavanjeIgreController gameControl;
    static PocetnaController FigureControl;

    private static final String MAIN_FXML = "org.unibl.etf.pj2.javaproject2022.Pocetna.fxml";
    @Override
    public void start(Stage stage) throws IOException, NevalidanBrojIgracaException, NevalidnaVelicinaMatriceException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Pocetna.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) throws IOException, NevalidanBrojIgracaException, NevalidnaVelicinaMatriceException {
        gameControl = new PodesavanjeIgreController();
        launch(HelloApplication.class);
    }
}
