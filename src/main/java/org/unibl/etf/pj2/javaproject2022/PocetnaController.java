package org.unibl.etf.pj2.javaproject2022;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.unibl.etf.pj2.javaproject2022.Igraci.Igrac;
import org.unibl.etf.pj2.javaproject2022.figure.Figura;
import org.unibl.etf.pj2.javaproject2022.figure.LebdecaFigura;
import org.unibl.etf.pj2.javaproject2022.figure.ObicnaFigura;
import org.unibl.etf.pj2.javaproject2022.figure.SuperBrzaFigura;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

import static java.lang.Thread.sleep;

public class PocetnaController {

    @FXML
    private ListView<Label> ListaFigura;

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

    public PocetnaController() {
    }

    @FXML
    void PlayButtonClick(ActionEvent event) throws IOException {
        String temp = PlayButton.toString();
        if (temp.contains("Pokreni")) {
            PlayButton.setText("Zaustavi");
            startIgre();
        } else PlayButton.setText("Pokreni");
    }

    @FXML
    void pregledTxtFajlovaClick(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("PregledIgre.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.show();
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
    private ArrayList<String> poljaSaDijamantima = new ArrayList<String>();
    private File folderSaIgrama = new File("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\java\\RezultatiIgre");
    private ArrayList<String> poljaSaRupama = new ArrayList<String>();

    private Background slikaDijamanta = new Background(new BackgroundImage((new Image("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\dijamant.png")),null,null,BackgroundPosition.CENTER,new BackgroundSize(10,10,false,false,true,true)));
    private Background slikaRupe = new Background(new BackgroundImage((new Image("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\rupa.png")),null,null,BackgroundPosition.CENTER,new BackgroundSize(10,10,false,false,true,true)));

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

    public void postaviIgrace() {
        switch (brojIgraca) {
            case 2:
                igarc1.setVisible(false);
                igrac2.setFill(Color.RED);
                igrac2.setText("Igrac1");
                listaIgraca.add(new Igrac(igrac2.getText(), Color.RED));
                igrac3.setFill(Color.GREEN);
                igrac3.setText("Igrac2");
                listaIgraca.add(new Igrac(igrac3.getText(), Color.GREEN));
                igrac4.setVisible(false);
                break;
            case 3:
                igarc1.setFill(Color.BLUE);
                listaIgraca.add(new Igrac(igarc1.getText(), Color.BLUE));
                igrac2.setFill(Color.RED);
                listaIgraca.add(new Igrac(igrac2.getText(), Color.RED));
                igrac3.setFill(Color.GREEN);
                listaIgraca.add(new Igrac(igrac3.getText(), Color.GREEN));
                igrac4.setVisible(false);
                break;
            case 4:
                igarc1.setFill(Color.BLUE);
                listaIgraca.add(new Igrac(igarc1.getText(), Color.BLUE));
                igrac2.setFill(Color.RED);
                listaIgraca.add(new Igrac(igrac2.getText(), Color.RED));
                igrac3.setFill(Color.GREEN);
                listaIgraca.add(new Igrac(igrac3.getText(), Color.GREEN));
                igrac4.setFill(Color.YELLOW);
                listaIgraca.add(new Igrac(igrac4.getText(), Color.YELLOW));
                break;
        }
    }

    public void postaviKarte() {
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\2.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\3.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\4.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\5.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\6.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\joker.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\1joker.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\d6.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\d16.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\d26.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\d36.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\d46.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\d4.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\d14.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\d24.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\d34.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\d44.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h2.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h12.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h22.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h32.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h42.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h3.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h13.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h23.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h33.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h43.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h5.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h15.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h25.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h35.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\h45.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c12.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c22.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c32.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c42.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c13.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c23.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c33.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c43.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c14.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c24.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c34.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c44.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c15.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c25.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c35.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c45.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c16.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c26.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c36.png");
        karteZaIgranje.add("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\c46.png");
    }

    public String randomKarta() {
        return karteZaIgranje.get(new Random().nextInt(0, karteZaIgranje.size() - 1));
    }

    public void startIgre() throws IOException {
        if (!igraZapoceta) {
            slikaKarte.setImage(new Image(randomKarta()));
            while (slikaKarte.getImage().getUrl().contains("joker"))
                postaviRupe();
            igraZapoceta = true;
        }
        Thread timer = new Thread(() -> {
            int vrijemeTrajanjaIgreSekunde = 0;
            int vrijemeTrajanjaIgreMinute = 0;
            if (tajmerIgreSekunde > 0)
                vrijemeTrajanjaIgreSekunde = tajmerIgreSekunde;
            else
                vrijemeTrajanjaIgreSekunde = 0;
            if (tajmerIgreMinute > 0)
                vrijemeTrajanjaIgreMinute = tajmerIgreMinute;
            else
                vrijemeTrajanjaIgreMinute = 0;
            while (!igraZavrsena) {
                if (!PlayButton.getText().contains("Pokreni")) {
                    String timerString = String.format("%d m %d s", vrijemeTrajanjaIgreMinute, vrijemeTrajanjaIgreSekunde);
                    if (vrijemeTrajanjaIgreSekunde > 59) {
                        vrijemeTrajanjaIgreMinute++;
                        vrijemeTrajanjaIgreSekunde = vrijemeTrajanjaIgreSekunde % 60;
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
            System.out.println("Igra zavrsena, trajanje : " + vrijemeTrajanjaIgreMinute + "m " + vrijemeTrajanjaIgreSekunde + "s");
        });
        timer.start();
        Thread playerThread = new Thread(() -> {
            Integer poljeFigure = 0;
            Random random = new Random();
            while (!igraZavrsena) {
                if (!PlayButton.getText().contains("Pokreni")) {
                    if (provjeriGame()) {
                        igraZavrsena = true;
                        continue;
                    }
                    int randomNumb = random.nextInt(0, brojIgraca);
                    int brojPoljaZaPreci = vrijednostSlike(slikaKarte.getImage().getUrl());
                    if (provjeriIgraca(listaIgraca.get(randomNumb))) {
                    } else {
                        for (Figura figura : listaIgraca.get(randomNumb).getListaFigura()) {
                            if (figura.isPropala() || figura.getPutanja().isEmpty() || figura.isZavrsilaIgru())
                                continue;
                            else {
                                brojPoljaZaPreci += figura.getBrojDijamanata();
                                if (figura.isSuperBrzaFigura()) brojPoljaZaPreci *= 2;
                                if (figura.getPredjenaPutanja().size() > 0) {
                                    int brisiDO = figura.getPutanja().lastIndexOf(figura.getPredjenaPutanja().get(figura.getPredjenaPutanja().size() - 1));
                                    for (int i = 0; i <= brisiDO; i++)
                                        figura.getPutanja().remove(0);
                                }
                                for (int i = 0; i < matrixDimension; i++) {
                                    for (Integer j = 0; j < matrixDimension; j++) {
                                        opisZnacenjaKarte.setText("Na potezu je " + listaIgraca.get(randomNumb).getImeIgraca() + " sa " + figura.tipFigure() + " " + figura.getIme() + " i krece se " + brojPoljaZaPreci + " polja!" + "\nBroj dijamanata: " + figura.getBrojDijamanata());
                                        if (poljeFigure >= figura.getPutanja().size()) {
                                            figura.setZavrsilaIgru(true);
                                            fieldMatrix[i][j].setStyle("-fx-background-color: WHITE");
                                            setFifguraList(figura);
                                            i = 10;
                                            break;
                                        }
                                        Integer trenutnoPolje = i * matrixDimension + j + 1;
                                       /* if (poljeFigure >= brojPoljaZaPreci) {
                                            fieldMatrix[i][j].setStyle("-fx-background-color: " + figura.bojaFigure());
                                            Integer tempZaRupu = trenutnoPolje-1;
                                            if (poljaSaRupama.contains(tempZaRupu.toString()) && !figura.isLetecaFigura()) {
                                                opisZnacenjaKarte.setText(figura.getIme() + " je upala u rupu i propala!");
                                                figura.setPropala(true);
                                                setFifguraList(figura);
                                                try {
                                                    sleep(1000);
                                                } catch (InterruptedException e) {
                                                    throw new RuntimeException(e);
                                                }
                                            }
                                            i = matrixDimension;
                                            break;
                                        }*/
                                        if (Objects.equals(figura.getPutanja().get(poljeFigure), trenutnoPolje.toString())) {
                                            if (poljaSaDijamantima.contains(trenutnoPolje.toString())) {
                                                figura.setBrojDijamanata(figura.getBrojDijamanata() + 1);
                                                poljaSaDijamantima.remove(trenutnoPolje.toString());
                                            }
                                            fieldMatrix[i][j].setStyle("-fx-background-color:" + figura.bojaFigure());
                                            figura.getPredjenaPutanja().add(trenutnoPolje.toString());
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
                                        if (poljeFigure >= brojPoljaZaPreci) {
                                            fieldMatrix[i][j].setStyle("-fx-background-color: " + figura.bojaFigure());
                                            if (poljaSaRupama.contains(trenutnoPolje.toString()) && !figura.isLetecaFigura()) {
                                                opisZnacenjaKarte.setText(figura.getIme() + " je upala u rupu i propala!");
                                                fieldMatrix[i][j].setBackground(slikaRupe);
                                                figura.setPropala(true);
                                                setFifguraList(figura);
                                                try {
                                                    sleep(1000);
                                                } catch (InterruptedException e) {
                                                    throw new RuntimeException(e);
                                                }
                                            }
                                            i = matrixDimension;
                                            break;
                                        }
                                    }
                                }
                            }
                            poljeFigure = 0;
                            try {
                                resetGarid(figura);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                            try {
                                sleep(1000);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                            break;
                        }
                    }
                }
            }
            try {
                txtFajlIgre();
                upisUFajl();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        playerThread.start();

        Thread ghostThread = new Thread(() -> {
            ArrayList<String> putanja;
            try {putanja = getPutanju();}
            catch (IOException e) {throw new RuntimeException(e);}
            int br=0;
            Random rand = new Random();
            while (!igraZavrsena) {
             int brojDijamanata = rand.nextInt(2, matrixDimension + 1);
               /* if (random == 1) {
                   while (brojDijamanata > 0) {
                        Integer slucajnoPolje = rand.nextInt(0, putanja.size());
                        for (int i = 0; i < matrixDimension; i++)
                            for (int j = 0; j < matrixDimension; j++) {
                                Integer trenutnoPolje = i * matrixDimension + j + 1;
                                if (Objects.equals(putanja.get(slucajnoPolje) , trenutnoPolje.toString())) {
                                    if(poljaSaDijamantima.contains(trenutnoPolje.toString()))
                                        brojDijamanata--;
                                    else {
                                        poljaSaDijamantima.add(trenutnoPolje.toString());
                                        fieldMatrix[i][j].setBackground(slikaDijamanta);
                                        brojDijamanata--;
                                        i = matrixDimension;
                                        break;
                                    }
                                }
                            }
                    }
                }*/
                while (brojDijamanata > 0) {
                    Integer randomPolje = rand.nextInt(0,putanja.size()-1);
                    int gate = rand.nextInt(0,2);
                    if(gate == 1)
                    {
                        int i = Integer.parseInt(putanja.get(randomPolje))/matrixDimension;
                        int j = Integer.parseInt(putanja.get(randomPolje))%matrixDimension-1;
                        Integer trenutnoPolje = i * matrixDimension + j + 1;
                        if(!poljaSaDijamantima.contains(trenutnoPolje.toString()) && !poljaSaRupama.contains(trenutnoPolje.toString())) {
                            poljaSaDijamantima.add(trenutnoPolje.toString());
                            fieldMatrix[i][j].setBackground(slikaDijamanta);
                        }
                        brojDijamanata--;
                    }
                    try {
                        sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
        ghostThread.start();
    }
    public void isprazniListuSaDijamantima()
    {
        if(!poljaSaDijamantima.isEmpty())
        {
            for (String dijamant: poljaSaDijamantima) {
                int i = Integer.parseInt(dijamant) / matrixDimension;
                int j = Integer.parseInt(dijamant) % matrixDimension - 1;
                fieldMatrix[i][j].setStyle("-fx-background-color:WHITE");
            }
            poljaSaDijamantima.clear();
        }
    }
    public void inicijalizacijaFigura() throws IOException {
        Random rand = new Random();
        for (int i = 0; i < brojIgraca; i++)
            for (int j = 0; j < 4; j++) {
                int randomNumber = rand.nextInt(0, 3);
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

    public void postaviListuFigura() {
        for (Igrac temp : listaIgraca) {
            for (int i = 0; i < temp.getListaFigura().size(); i++)
                ListaFigura.getItems().add(new Label(temp.getListaFigura().get(i).getIme()));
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

    public int vrijednostSlike(String slika) {
        if (slika.contains("1.png"))
            return 1;
        else if (slika.contains("2.png"))
            return 2;
        else if (slika.contains("3.png"))
            return 3;
        else if (slika.contains("4.png"))
            return 4;
        else if (slika.contains("5.png"))
            return 5;
        else if (slika.contains("6.png"))
            return 6;
        else return 0;
    }

    public void resetGarid(Figura figura) throws IOException {
        int br = 0;
        if(figura.getPredjenaPutanja().isEmpty()) return;
        for (int i = 0; i < matrixDimension; i++) {
            for (int j = 0; j < matrixDimension; j++) {
                if (Integer.parseInt(figura.getPredjenaPutanja().get(br)) < i * matrixDimension + j + 1) {
                    i = 0;
                    j = 0;
                }
                Integer trenutnoPolje = i * matrixDimension + j + 1;
                if (Integer.parseInt(figura.getPredjenaPutanja().get(br)) == trenutnoPolje) {
                    if (poljaSaRupama.contains(trenutnoPolje.toString()))
                        fieldMatrix[i][j].setBackground(slikaRupe);
                    else if (poljaSaDijamantima.contains(trenutnoPolje.toString()))
                        fieldMatrix[i][j].setBackground(slikaDijamanta);
                    else
                        fieldMatrix[i][j].setStyle("-fx-background-color: WHITE");
                    br++;
                    if (br == figura.getPredjenaPutanja().size()) {
                        slikaKarte.setImage(new Image(randomKarta()));
                        while (slikaKarte.getImage().getUrl().contains("joker"))
                            postaviRupe();
                        return;
                    }
                }
            }
        }
    }

    public boolean provjeriIgraca(Igrac igrac) {
        int br=0;
        for (Figura figura : igrac.getListaFigura()
        ) {
            if (figura.isPropala() == true || figura.isZavrsilaIgru()==true) br++;
        }
        if (br == 4) return true;
        else return false;
    }
    public boolean provjeriGame()
    {
        int br=0;
        for (Igrac temp: listaIgraca) {
            if(provjeriIgraca(temp))
                br++;
        }
        if(br==brojIgraca) return true; else return false;
    }

    public void postaviRupe() throws IOException {
        ArrayList<String> putanja = getPutanju();
        Integer brojRupa = getBrojRupa();
        Random rand = new Random();
        while (brojRupa > 0) {
            int brojRupe = rand.nextInt(0, putanja.size());
            for (int i = 0; i < matrixDimension; i++)
                for (int j = 0; j < matrixDimension; j++) {
                    Integer trenutnoPolje = i * matrixDimension + j + 1;
                    if (Integer.parseInt(putanja.get(brojRupe)) == trenutnoPolje) {
                        fieldMatrix[i][j].setBackground(slikaRupe);
                        if(poljaSaRupama.contains(trenutnoPolje.toString()))
                        {
                            brojRupa--;
                            i=10;
                            j=10;
                        }
                        else
                        {
                            poljaSaRupama.add(trenutnoPolje.toString());
                            brojRupa--;
                            i = 10;
                            j = 10;
                        }
                    }
                }
        }
        slikaKarte.setImage(new Image(randomKarta()));
    }

    public Integer getBrojRupa() throws IOException {
        String filePath = "src\\main\\resources\\org\\unibl\\etf\\pj2\\javaproject2022\\Podesavanja.txt";
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line = "";
        String helper = "n=";
        while ((line = br.readLine()) != null) {
            if (line.contains(helper)) {
                line = line.substring(2);
                return Integer.parseInt(line);
            }
        }
        return 0;
    }

    public void setFifguraList(Figura figura) {
        for (int i = 0; i < ListaFigura.getItems().size(); i++) {
            if (ListaFigura.getItems().get(i).getText() == figura.getIme()) {
                if (figura.isPropala())
                    ListaFigura.getItems().get(i).setStyle("-fx-background-color: RED");
                else if (figura.isZavrsilaIgru())
                    ListaFigura.getItems().get(i).setStyle("-fx-background-color: GREEN");
            }
        }
    }
    public void kretanjeFigura() throws IOException {
        Label figura = ListaFigura.getSelectionModel().getSelectedItem();
        Figura figuraZaPrikaz = nadjiFiguru(figura.toString());
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("KretanjeFigura.fxml"));
        KretanjeFigura controller = new KretanjeFigura(figuraZaPrikaz);
        loader.setController(controller);
        Parent root = loader.load();
        Stage stage = new Stage();
        stage.setScene(new Scene(root,800,600));
        stage.show();
    }
    public Figura nadjiFiguru(String imeFigure)
    {
        for (Igrac igrac: listaIgraca) {
            for (Figura temp : igrac.getListaFigura()) {
                if(imeFigure.contains(temp.getIme()))
                    return temp;
            }
        }
        return null;
    }
    public String simbolFigure(Figura figura)
    {
        if(figura.isLetecaFigura()) return "L";
        else if (figura.isSuperBrzaFigura()) return "S";
        else return "O";
    }
    public void txtFajlIgre() throws IOException {
        Integer br = 1;
        if(folderSaIgrama.listFiles()!=null) br=folderSaIgrama.listFiles().length + 1;
        String putanjaFajlaIgrice = folderSaIgrama.toString() + "\\IGRA" + br.toString() + ".txt";
        Files.createFile(Paths.get(putanjaFajlaIgrice));
    }
    public void upisUFajl() throws IOException {
        Integer br = 1;
        int duzinaPutanje = getPutanju().size();
        if (folderSaIgrama.listFiles() != null) br = folderSaIgrama.listFiles().length;
        String putanjaFajlaIgrice = folderSaIgrama.toString() + "\\IGRA" + br.toString() + ".txt";
        FileWriter writer = new FileWriter(putanjaFajlaIgrice);
        for (Igrac igrac : listaIgraca) {
        writer.write("=================================================\n" + igrac.getImeIgraca() + "\n");
        for (Figura temp : igrac.getListaFigura()) {
            writer.write(temp.getIme() + ", " + temp.bojaFigure() + ", " + temp.tipFigure() + "\n");
            writer.write("Putanja:\n" + temp.toString() + "\n");
            if (temp.getPredjenaPutanja().size() == duzinaPutanje) writer.write("Uspjesno zavrsila igru!\n\n");
            else writer.write("Nije zavrsila igru!\n\n");
            writer.flush();
        }
    }
        writer.close();
    }
}
