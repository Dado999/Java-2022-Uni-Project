package org.unibl.etf.pj2.javaproject2022;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import org.unibl.etf.pj2.javaproject2022.Igraci.Igrac;
import org.unibl.etf.pj2.javaproject2022.figure.Figura;
import org.unibl.etf.pj2.javaproject2022.figure.LebdecaFigura;
import org.unibl.etf.pj2.javaproject2022.figure.ObicnaFigura;
import org.unibl.etf.pj2.javaproject2022.figure.SuperBrzaFigura;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

import static java.lang.Thread.sleep;

public class PocetnaController {

    @FXML
    private ListView<String> ListaFigura;

    @FXML
    private Button PlayButton;

    @FXML
    private Label brojOdigranihIgara;

    @FXML
    private Text igarc1;

    @FXML
    private Text igrac2;

    @FXML
    private Text igrac3;

    @FXML
    private Text igrac4;

    @FXML
    private TextArea opisZnacenjaKarte;

    @FXML
    private HBox matrica;

    @FXML
    private Button pregledTxtFajlova;

    @FXML
    private ImageView slikaKarte;

    @FXML
    private Label vrijemeTrajanjaIgre;

    @FXML
    void PlayButtonClick(ActionEvent event) {
        String temp = PlayButton.toString();
        if(temp.contains("Pokreni")) {
            PlayButton.setText("Zaustavi");
            startIgre();
        }
        else PlayButton.setText("Pokreni");
    }

    @FXML
    void pregledTxtFajlovaClick(ActionEvent event) {

    }

    private StackPane[][] fieldMatrix;
    private Integer matrixDimension;
    private Integer brojIgraca;
    private ArrayList<String> karteZaIgranje = new ArrayList<String>();
    private boolean igraZavrsena = false;
    private boolean igraZapoceta = false;
    private int tajmerIgreSekunde;
    private int tajmerIgreMinute;
    private ArrayList<Igrac> listaIgraca = new ArrayList<Igrac>();

    @FXML
    public void initialize() throws IOException {
        this.matrixDimension = HelloApplication.gameControl.getVelicinaMatriceInt();
        this.brojIgraca = HelloApplication.gameControl.getBrojIgracaInt();
        fieldMatrix = new StackPane[matrixDimension][matrixDimension];
        GridPane gridPane = createGridPane(matrixDimension, fieldMatrix);
        matrica.getChildren().add(1, gridPane);
        postaviKarte();
        postaviIgrace();
        inicijalizacijaFigura();
    }

    public static GridPane createGridPane(int matrixDimension, StackPane[][] fieldMatrix) {
        GridPane gridPane = new GridPane();
        gridPane.setGridLinesVisible(false);
        gridPane.setHgap(2);
        gridPane.setVgap(2);
        for (int i = 0; i < matrixDimension; i++) {
            for (int j = 0; j < matrixDimension; j++) {
                int number = i * matrixDimension + j + 1;
                StackPane field = new StackPane();
                field.setStyle("-fx-background-color: WHITE");
                field.setAlignment(Pos.CENTER);
                field.setBorder(new Border(new BorderStroke(Color.BLACK, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, new BorderWidths(0.2))));
                Label labelDown = new Label(Integer.toString(number));
                labelDown.setAlignment(Pos.CENTER);
                labelDown.setPrefHeight(300);
                labelDown.setPrefWidth(200);
                field.getChildren().addAll(labelDown);
                gridPane.add(field, j, i);
                fieldMatrix[i][j] = field;
            }
        }
        return gridPane;
    }
    public void postaviIgrace()
    {
        switch(brojIgraca)
        {
            case 2 :
                igarc1.setVisible(false);
                igrac2.setFill(Color.RED);
                igrac2.setText("Igrac1");
                listaIgraca.add(new Igrac(igrac2.getText(),Color.RED));
                igrac3.setFill(Color.GREEN);
                igrac3.setText("Igrac2");
                listaIgraca.add(new Igrac(igrac3.getText(),Color.GREEN));
                igrac4.setVisible(false);
                break;
            case 3:
                igarc1.setFill(Color.BLUE);
                listaIgraca.add(new Igrac(igarc1.getText(),Color.BLUE));
                igrac2.setFill(Color.RED);
                listaIgraca.add(new Igrac(igrac2.getText(),Color.RED));
                igrac3.setFill(Color.GREEN);
                listaIgraca.add(new Igrac(igrac3.getText(),Color.GREEN));
                igrac4.setVisible(false);
                break;
            case 4:
                igarc1.setFill(Color.BLUE);
                listaIgraca.add(new Igrac(igarc1.getText(),Color.BLUE));
                igrac2.setFill(Color.RED);
                listaIgraca.add(new Igrac(igrac2.getText(),Color.RED));
                igrac3.setFill(Color.GREEN);
                listaIgraca.add(new Igrac(igrac3.getText(),Color.GREEN));
                igrac4.setFill(Color.YELLOW);
                listaIgraca.add(new Igrac(igrac4.getText(),Color.YELLOW));
                break;
        }
    }
    public void postaviKarte()
    {
        karteZaIgranje.add("C:\\Users\\Lenovo-Gamer\\Desktop\\ProjekatIzJave2022\\src\\main\\resources\\karte\\2.png");
        karteZaIgranje.add("C:\\Users\\Lenovo-Gamer\\Desktop\\ProjekatIzJave2022\\src\\main\\resources\\karte\\3.png");
        karteZaIgranje.add("C:\\Users\\Lenovo-Gamer\\Desktop\\ProjekatIzJave2022\\src\\main\\resources\\karte\\4.png");
        karteZaIgranje.add("C:\\Users\\Lenovo-Gamer\\Desktop\\ProjekatIzJave2022\\src\\main\\resources\\karte\\5.png");
        karteZaIgranje.add("C:\\Users\\Lenovo-Gamer\\Desktop\\ProjekatIzJave2022\\src\\main\\resources\\karte\\joker.png");
    }
    public String randomKarta()
    {
        return karteZaIgranje.get(new Random().nextInt(0,4));
    }
    public void startIgre()
    {
        if(!igraZapoceta) {
            slikaKarte.setImage(new Image(randomKarta()));
            igraZapoceta = true;
        }
        Thread timer = new Thread(() -> {
            int vrijemeTrajanjaIgreSekunde = 0;
            int vrijemeTrajanjaIgreMinute = 0;
            if(tajmerIgreSekunde>0)
                vrijemeTrajanjaIgreSekunde=tajmerIgreSekunde;
            else
                vrijemeTrajanjaIgreSekunde=0;
            if(tajmerIgreMinute>0)
                vrijemeTrajanjaIgreMinute=tajmerIgreMinute;
            else
                vrijemeTrajanjaIgreMinute=0;
            while (!igraZavrsena) {
                if (!PlayButton.getText().contains("Pokreni")) {
                    String timerString = String.format("%d m %d s", vrijemeTrajanjaIgreMinute,vrijemeTrajanjaIgreSekunde);
                    if(vrijemeTrajanjaIgreSekunde>59)
                    {
                       vrijemeTrajanjaIgreMinute++;
                       vrijemeTrajanjaIgreSekunde=vrijemeTrajanjaIgreSekunde%60;
                    }
                    Platform.runLater(() -> vrijemeTrajanjaIgre.setText(timerString));
                    try {
                        sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    vrijemeTrajanjaIgreSekunde++;
                    this.tajmerIgreSekunde = vrijemeTrajanjaIgreSekunde;
                    this.tajmerIgreMinute = vrijemeTrajanjaIgreMinute;
                }
            }
        });
        timer.start();
        Thread playerThread = new Thread( () -> {
            Integer poljeFigure=0;
           Random random = new Random();
           while(!igraZavrsena) {
               if(brojIgraca==0){
                   igraZavrsena = true;
                   Alert a = new Alert(Alert.AlertType.CONFIRMATION);
                   a.show();
                   continue;
               }
               int randomNumb = random.nextInt(0, brojIgraca);
               int brojPoljaZaPreci = vrijednostSlike(slikaKarte.getImage().getUrl());
               if(provjeriIgraca(listaIgraca.get(randomNumb))) {
                   listaIgraca.remove(listaIgraca.get(randomNumb));
                   continue;
               }
               else
               {
                   for (Figura figura: listaIgraca.get(randomNumb).getListaFigura()) {
                       if (figura.isPropala() || figura.getPutanja().isEmpty() || figura.isZavrsilaIgru())
                           continue;
                       else
                       {
                           brojPoljaZaPreci+=figura.getBrojDijamanata();
                           if(figura.getPredjenaPutanja().size()>0) {
                               int brisiDO = figura.getPutanja().lastIndexOf(figura.getPredjenaPutanja().get(figura.getPredjenaPutanja().size() - 1));
                               for (int i = 0; i <= brisiDO; i++)
                                   figura.getPutanja().remove(0);
                           }
                           for (int i = 0; i < matrixDimension; i++) {
                               for (Integer j = 0; j < matrixDimension; j++) {
                                   opisZnacenjaKarte.setText("Na potezu je " +  listaIgraca.get(randomNumb).getImeIgraca() + " sa figurom:" + figura.getIme() + " i krece se " + brojPoljaZaPreci + " polja!");
                                   if (poljeFigure >= figura.getPutanja().size()) {
                                       figura.setZavrsilaIgru(true);
                                       if(provjeriIgraca(listaIgraca.get(randomNumb)))
                                           brojIgraca--;
                                       i=10;
                                       break;
                                   };
                                   if (poljeFigure >= brojPoljaZaPreci) break;
                                   Integer trenutnoPolje = i * matrixDimension + j + 1;
                                   if (Objects.equals(figura.getPutanja().get(poljeFigure), trenutnoPolje.toString())) {
                                       fieldMatrix[i][j].setStyle("-fx-background-color: " + bojaFigure(figura));
                                       figura.getPredjenaPutanja().add(figura.getPutanja().get(poljeFigure));
                                       poljeFigure++;
                                       try {
                                           sleep(1000);
                                       } catch (InterruptedException e) {
                                           throw new RuntimeException(e);
                                       }
                                   } else if (Integer.parseInt(figura.getPutanja().get(poljeFigure)) < trenutnoPolje) {
                                       i = 0;
                                       j = 0;
                                   }
                               }
                           }
                    }
                           poljeFigure=0;
                           resetGarid(figura);
                       try {
                           sleep(1000);
                       } catch (InterruptedException e) {
                           throw new RuntimeException(e);
                       }
                       break;
                   }
               }
           }
        });
        playerThread.start();
    }
    public void inicijalizacijaFigura() throws IOException {
        Random rand = new Random();
        for (int i = 0; i < brojIgraca; i++)
            for (int j = 0; j < 4; j++) {
                int randomNumber = rand.nextInt(0, 2);
                switch (randomNumber) {
                    case 0:
                        Color temp = listaIgraca.get(i).getBojaIgraca();
                        ObicnaFigura obicnaFigura = new ObicnaFigura(temp);
                        ArrayList<String> tempArray = getPutanju();
                        obicnaFigura.setPutanja(tempArray);
                        listaIgraca.get(i).getListaFigura().add(obicnaFigura);
                        break;
                    case 1:
                        Color temp1 = listaIgraca.get(i).getBojaIgraca();
                        LebdecaFigura lebdecaFigura = new LebdecaFigura(temp1);
                        ArrayList<String> tempArray1 = getPutanju();
                        lebdecaFigura.setPutanja(tempArray1);
                        listaIgraca.get(i).getListaFigura().add(lebdecaFigura);
                        break;
                    case 2:
                        Color temp2 = listaIgraca.get(i).getBojaIgraca();
                        SuperBrzaFigura superBrzaFigura = new SuperBrzaFigura(temp2);
                        ArrayList<String> tempArray2 = getPutanju();
                        superBrzaFigura.setPutanja(tempArray2);
                        listaIgraca.get(i).getListaFigura().add(superBrzaFigura);
                        break;
                }
            }
        postaviListuFigura();
    }
    public void postaviListuFigura()
    {
        for (Igrac temp : listaIgraca) {
            for(int i = 0; i < temp.getListaFigura().size(); i++)
            ListaFigura.getItems().add(temp.getListaFigura().get(i).getIme());
        }
    }
    public ArrayList<String> getPutanju() throws IOException {
        String filePath = "src\\main\\resources\\org\\unibl\\etf\\pj2\\javaproject2022\\Podesavanja.txt";
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line = "";
        String helper = "Putanja" + matrixDimension.toString();
        while ((line = br.readLine()) != null) {
            if (line.contains(helper)) {
                line = line.substring(9);
                String[] helpArray = line.split(",");
                ArrayList<String> helpArrayList = new ArrayList<String>();
                for (int i = 0; i < helpArray.length; i++)
                    helpArrayList.add(helpArray[i]);
                return helpArrayList;
            }
        }
        return null;
    }
    public int vrijednostSlike(String slika)
    {
        if(slika.contains("1.png"))
            return 1;
        else if(slika.contains("2.png"))
            return 2;
        else if(slika.contains("3.png"))
            return 3;
        else if(slika.contains("4.png"))
            return 4;
        else if(slika.contains("5.png"))
            return 5;
        else return 0;
    }
    public String bojaFigure(Figura a)
    {
        String boja = a.getBoja().toString();
        if (boja.equals("0x0000ffff")) return "BLUE";
        else if (boja.equals("0x008000ff")) return "GREEN";
        else if (boja.equals("0xff0000ff")) return "RED";
        else return "YELLOW";
    }
    public void resetGarid(Figura figura)
    {
        int br = figura.getPredjenaPutanja().size() - vrijednostSlike(slikaKarte.getImage().getUrl());
        for (int i = 0; i < matrixDimension; i++)
        {
            for (int j = 0; j < matrixDimension; j++)
            {
                if (Integer.parseInt(figura.getPredjenaPutanja().get(br)) < i * matrixDimension + j + 1)
                {
                    i = 0;
                    j = 0;
                }
                if (Integer.parseInt(figura.getPredjenaPutanja().get(br)) == i * matrixDimension + j + 1)
                {
                    fieldMatrix[i][j].setStyle("-fx-background-color: WHITE");
                    br++;
                    if (br == figura.getPredjenaPutanja().size())
                    {
                        slikaKarte.setImage(new Image(randomKarta()));
                        return;
                    }
                }
            }
        }
    }
    public boolean provjeriIgraca(Igrac igrac)
    {
        int br=0;
        for (Figura figura: igrac.getListaFigura()
             ) {
            if (figura.isPropala()==true || figura.isZavrsilaIgru()==true) br++;
        }
        if(br==4) return true;
        else return false;
    }

}
