package org.unibl.etf.pj2.javaproject2022;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Objects;

public class PregledIgre {

    @FXML
    private ListView<Label> listaIgara;

    @FXML
    private TextArea textFajIIgre;

    private final File folderSaIgrama = new File("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\java\\RezultatiIgre");

    @FXML
    public void initialize()
    {
        for (File temp: Objects.requireNonNull(folderSaIgrama.listFiles())) {
            listaIgara.getItems().add(new Label(temp.getName()));
        }
    }
    @FXML
    void ispisTXTfajla() throws IOException {
        Label igra = listaIgara.getSelectionModel().getSelectedItem();
        String currentLine;
        for (File temp: Objects.requireNonNull(folderSaIgrama.listFiles())) {
            if(Objects.equals(temp.getName(),igra.getText()))
            {
                BufferedReader reader = new BufferedReader(new FileReader(temp.getAbsolutePath()));
                while((currentLine = reader.readLine()) != null)
                    textFajIIgre.appendText(currentLine + "\n");
                break;
            }
        }
    }
}
