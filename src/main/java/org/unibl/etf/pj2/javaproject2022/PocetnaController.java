package org.unibl.etf.pj2.javaproject2022;

import javafx.application.Platform;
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
import java.util.Collections;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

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
    private ImageView slikaKarte;
    @FXML
    private Label vrijemeTrajanjaIgre;
    @FXML
    void PlayButtonClick() throws IOException {
        String temp = PlayButton.toString();
        if (temp.contains("Pokreni")) {
            PlayButton.setText("Zaustavi");
            startIgre();
        } else PlayButton.setText("Pokreni");
    }

    @FXML
    void pregledTxtFajlovaClick() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("PregledIgre.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.show();
    }

    private StackPane[][] fieldMatrix;
    private Integer matrixDimension;
    private Integer brojIgraca;
    private final ArrayList<String> karteZaIgranje = new ArrayList<>();
    private boolean igraZavrsena = false;
    private boolean igraZapoceta = false;
    private int tajmerIgreSekunde;
    private int tajmerIgreMinute;
    private ArrayList<Igrac> listaIgraca = new ArrayList<>();
    private ArrayList<String> poljaSaDijamantima = new ArrayList<>();
    private final File folderSaIgrama = new File("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\java\\RezultatiIgre");
    private ArrayList<String> poljaSaRupama = new ArrayList<>();

    private final Background slikaDijamanta = new Background(new BackgroundImage((new Image("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\dijamant.png")),null,null,BackgroundPosition.CENTER,new BackgroundSize(10,10,false,false,true,true)));
    private final Background slikaRupe = new Background(new BackgroundImage((new Image("C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\karte\\rupa.png")),null,null,BackgroundPosition.CENTER,new BackgroundSize(10,10,false,false,true,true)));
    private Lock lock = new ReentrantLock();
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
        brojOdigranihIgara.setText(String.valueOf(Objects.requireNonNull(folderSaIgrama.listFiles()).length));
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
            case 2 -> {
                igarc1.setVisible(false);
                igrac2.setFill(Color.RED);
                igrac2.setText("Igrac1");
                listaIgraca.add(new Igrac(igrac2.getText(), Color.RED));
                igrac3.setFill(Color.GREEN);
                igrac3.setText("Igrac2");
                listaIgraca.add(new Igrac(igrac3.getText(), Color.GREEN));
                igrac4.setVisible(false);
            }
            case 3 -> {
                igarc1.setFill(Color.BLUE);
                listaIgraca.add(new Igrac(igarc1.getText(), Color.BLUE));
                igrac2.setFill(Color.RED);
                listaIgraca.add(new Igrac(igrac2.getText(), Color.RED));
                igrac3.setFill(Color.GREEN);
                listaIgraca.add(new Igrac(igrac3.getText(), Color.GREEN));
                igrac4.setVisible(false);
            }
            case 4 -> {
                igarc1.setFill(Color.BLUE);
                listaIgraca.add(new Igrac(igarc1.getText(), Color.BLUE));
                igrac2.setFill(Color.RED);
                listaIgraca.add(new Igrac(igrac2.getText(), Color.RED));
                igrac3.setFill(Color.GREEN);
                listaIgraca.add(new Igrac(igrac3.getText(), Color.GREEN));
                igrac4.setFill(Color.YELLOW);
                listaIgraca.add(new Igrac(igrac4.getText(), Color.YELLOW));
            }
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
            postaviRupe();
            slikaKarte.setImage(new Image(randomKarta()));
            while (slikaKarte.getImage().getUrl().contains("joker"))
                postaviRupe();
            igraZapoceta = true;
        }
        Thread timer = new Thread(() -> {
            int vrijemeTrajanjaIgreSekunde;
            int vrijemeTrajanjaIgreMinute;
            vrijemeTrajanjaIgreSekunde = Math.max(tajmerIgreSekunde, 0);
            vrijemeTrajanjaIgreMinute = Math.max(tajmerIgreMinute, 0);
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
            int poljeFigure = 0;
            Random random = new Random();
            while (!igraZavrsena) {
                if (!PlayButton.getText().contains("Pokreni")) {
                    if (provjeriGame()) {
                        igraZavrsena = true;
                        continue;
                    }
                    int randomNumb = random.nextInt(0, brojIgraca);
                    int brojPoljaZaPreci = vrijednostSlike(slikaKarte.getImage().getUrl());
                    if (provjeriIgraca(listaIgraca.get(randomNumb)));
                    else {
                        for (Figura figura : listaIgraca.get(randomNumb).getListaFigura()) {
                            if (figura.isPropala() || figura.getPutanja().isEmpty() || figura.isZavrsilaIgru())
                                continue;
                            else {
                                if (figura.isSuperBrzaFigura()) brojPoljaZaPreci *= 2;
                                brojPoljaZaPreci += figura.getBrojDijamanata();
                                if (figura.getPredjenaPutanja().size() > 0) {
                                    int brisiDO = figura.getPutanja().lastIndexOf(figura.getPredjenaPutanja().get(figura.getPredjenaPutanja().size() - 1));
                                    if (brisiDO >= 0) {
                                        figura.getPutanja().subList(0, brisiDO + 1).clear();
                                    }
                                }
                                for (int i = 0; i < matrixDimension; i++) {
                                    for (int j = 0; j < matrixDimension; j++) {
                                        opisZnacenjaKarte.setText("Na potezu je " + listaIgraca.get(randomNumb).getImeIgraca() + " sa " + figura.tipFigure() + " " + figura.getIme() + " i krece se " + brojPoljaZaPreci + " polja!" + "\nBroj dijamanata: " + figura.getBrojDijamanata());
                                        if (poljeFigure >= figura.getPutanja().size()) {
                                            figura.setZavrsilaIgru(true);
                                            fieldMatrix[i][j].setBackground(new Background(new BackgroundFill(Color.WHITE,null,null)));
                                            setFifguraList(figura);
                                            i = 10;
                                            break;
                                        }
                                        int trenutnoPolje = i * matrixDimension + j + 1;
                                        if (Objects.equals(figura.getPutanja().get(poljeFigure), Integer.toString(trenutnoPolje))) {
                                            if (poljaSaDijamantima.contains(Integer.toString(trenutnoPolje))) {
                                                figura.setBrojDijamanata(figura.getBrojDijamanata() + 1);
                                            }
                                        if(fieldMatrix[i][j].getBackground()!=null) fieldMatrix[i][j].setBackground(null);
                                            fieldMatrix[i][j].setBackground(new Background(new BackgroundFill(figura.getBoja(),null,null)));
                                            figura.getPredjenaPutanja().add(Integer.toString(trenutnoPolje));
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
                                            fieldMatrix[i][j].setBackground(new Background(new BackgroundFill(figura.getBoja(),null,null)));
                                            if (poljaSaRupama.contains(Integer.toString(trenutnoPolje)) && !figura.isLetecaFigura()) {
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
            Random rand = new Random();
            while (!igraZavrsena) {
                if (!PlayButton.getText().contains("Pokreni")) {
                    if (provjeriGame()) {
                        igraZavrsena = true;
                        continue;
                    }
                int brojDijamanata = rand.nextInt(2, matrixDimension + 1);
                while (brojDijamanata > 0) {
                    int randomPolje = rand.nextInt(0, putanja.size() - 1);
                    int gate = rand.nextInt(0, 2);
                    if (gate == 1) {
                        int i = Integer.parseInt(putanja.get(randomPolje)) / matrixDimension;
                        int j = Integer.parseInt(putanja.get(randomPolje)) % matrixDimension - 1;
                        if (j == -1) j = matrixDimension - 1;
                        int trenutnoPolje = i * matrixDimension + j + 1;
                        if (!poljaSaDijamantima.contains(Integer.toString(trenutnoPolje)) && !poljaSaRupama.contains(Integer.toString(trenutnoPolje)) && provjeriPolje(i, j)) {
                            if (lock.tryLock()) {
                                try {
                                    poljaSaDijamantima.add(Integer.toString(trenutnoPolje));
                                    fieldMatrix[i][j].setBackground(slikaDijamanta);
                                } finally {
                                    lock.unlock();
                                }
                            }
                        }
                        brojDijamanata--;
                    }
                }
                try {
                    sleep(5000);
                    if (lock.tryLock()) {
                        try {
                            isprazniListuSaDijamantima();
                        } finally {
                            lock.unlock();
                        }
                    }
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
                if(j==-1) j=matrixDimension-1;
                if(provjeriPolje(i,j))
                    fieldMatrix[i][j].setBackground(new Background(new BackgroundFill(Color.WHITE,null,null)));
            }
            poljaSaDijamantima.clear();
        }
    }
    public boolean provjeriPolje(int i, int j)
    {
        Background pozadinaPolja = fieldMatrix[i][j].getBackground();
        if(pozadinaPolja == slikaDijamanta) return true;
        if(pozadinaPolja==null || pozadinaPolja.getFills().isEmpty() ) return false;
        else {
            Color bojaPolja = (Color)pozadinaPolja.getFills().get(0).getFill();
            return bojaPolja == Color.WHITE;
        }
    }
    public void inicijalizacijaFigura() throws IOException {
        Random rand = new Random();
        for (int i = 0; i < brojIgraca; i++)
            for (int j = 0; j < 4; j++) {
                int randomNumber = rand.nextInt(0, 3);
                switch (randomNumber) {
                    case 0 -> {
                        Color temp = listaIgraca.get(i).getBojaIgraca();
                        ObicnaFigura obicnaFigura = new ObicnaFigura(temp);
                        ArrayList<String> tempArray = getPutanju();
                        obicnaFigura.setPutanja(tempArray);
                        listaIgraca.get(i).getListaFigura().add(obicnaFigura);
                    }
                    case 1 -> {
                        Color temp1 = listaIgraca.get(i).getBojaIgraca();
                        LebdecaFigura lebdecaFigura = new LebdecaFigura(temp1);
                        ArrayList<String> tempArray1 = getPutanju();
                        lebdecaFigura.setPutanja(tempArray1);
                        listaIgraca.get(i).getListaFigura().add(lebdecaFigura);
                    }
                    case 2 -> {
                        Color temp2 = listaIgraca.get(i).getBojaIgraca();
                        SuperBrzaFigura superBrzaFigura = new SuperBrzaFigura(temp2);
                        ArrayList<String> tempArray2 = getPutanju();
                        superBrzaFigura.setPutanja(tempArray2);
                        listaIgraca.get(i).getListaFigura().add(superBrzaFigura);
                    }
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
        String line;
        String helper = "Putanja" + matrixDimension.toString();
        while ((line = br.readLine()) != null) {
            if (line.contains(helper)) {
                line = line.substring(9);
                String[] helpArray = line.split(",");
                ArrayList<String> helpArrayList = new ArrayList<>();
                Collections.addAll(helpArrayList, helpArray);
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
                int trenutnoPolje = i * matrixDimension + j + 1;
                if (Integer.parseInt(figura.getPredjenaPutanja().get(br)) == trenutnoPolje) {
                    if (poljaSaRupama.contains(Integer.toString(trenutnoPolje)))
                        fieldMatrix[i][j].setBackground(slikaRupe);
                    else if (poljaSaDijamantima.contains(Integer.toString(trenutnoPolje)))
                        fieldMatrix[i][j].setBackground(slikaDijamanta);
                    else
                        fieldMatrix[i][j].setBackground(new Background(new BackgroundFill(Color.WHITE,null,null)));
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
            if (figura.isPropala() || figura.isZavrsilaIgru()) br++;
        }
        return br == 4;
    }
    public boolean provjeriGame()
    {
        int br=0;
        for (Igrac temp: listaIgraca) {
            if(provjeriIgraca(temp))
                br++;
        }
        return br == brojIgraca;
    }

    public void postaviRupe() throws IOException {
        ArrayList<String> putanja = getPutanju();
        Integer brojRupa = getBrojRupa();
        Random rand = new Random();
        while (brojRupa > 0) {
            int brojRupe = rand.nextInt(0, putanja.size());
            for (int i = 0; i < matrixDimension; i++)
                for (int j = 0; j < matrixDimension; j++) {
                    int trenutnoPolje = i * matrixDimension + j + 1;
                    if (Integer.parseInt(putanja.get(brojRupe)) == trenutnoPolje) {
                        fieldMatrix[i][j].setBackground(slikaRupe);
                        if (!poljaSaRupama.contains(Integer.toString(trenutnoPolje))) {
                            poljaSaRupama.add(Integer.toString(trenutnoPolje));
                        }
                        brojRupa--;
                        i=10;
                        j=10;
                    }
                }
        }
        slikaKarte.setImage(new Image(randomKarta()));
    }

    public Integer getBrojRupa() throws IOException {
        String filePath = "src\\main\\resources\\org\\unibl\\etf\\pj2\\javaproject2022\\Podesavanja.txt";
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;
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
            if (Objects.equals(ListaFigura.getItems().get(i).getText(), figura.getIme())) {
                if (figura.isPropala())
                    ListaFigura.getItems().get(i).setBackground(new Background(new BackgroundFill(Color.RED,null,null)));
                else if (figura.isZavrsilaIgru())
                    ListaFigura.getItems().get(i).setBackground(new Background(new BackgroundFill(Color.GREEN,null,null)));
            }
        }
    }
    public void kretanjeFigura() throws IOException {
        Label figura = ListaFigura.getSelectionModel().getSelectedItem();
        Figura figuraZaPrikaz = nadjiFiguru(figura.getText());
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
                if(temp.getIme().contains(imeFigure))
                    return temp;
            }
        }
        return null;
    }
    public void txtFajlIgre() throws IOException {
        int br = 1;
        if(folderSaIgrama.listFiles()!=null) br= Objects.requireNonNull(folderSaIgrama.listFiles()).length + 1;
        String putanjaFajlaIgrice = folderSaIgrama + "\\IGRA" + br + ".txt";
        Files.createFile(Paths.get(putanjaFajlaIgrice));
    }
    public void upisUFajl() throws IOException {
        int br = 1;
        int duzinaPutanje = getPutanju().size();
        if (folderSaIgrama.listFiles() != null) br = Objects.requireNonNull(folderSaIgrama.listFiles()).length;
        String putanjaFajlaIgrice = folderSaIgrama + "\\IGRA" + br + ".txt";
        FileWriter writer = new FileWriter(putanjaFajlaIgrice);
        for (Igrac igrac : listaIgraca) {
        writer.write("=================================================\n" + igrac.getImeIgraca() + "\n");
        for (Figura temp : igrac.getListaFigura()) {
            writer.write(temp.getIme() + ", " + temp.bojaFigure() + ", " + temp.tipFigure() + "\n");
            writer.write("Putanja:\n" + temp + "\n");
            if (temp.getPredjenaPutanja().size() == duzinaPutanje) writer.write("Uspjesno zavrsila igru!\n\n");
            else writer.write("Nije zavrsila igru!\n\n");
            writer.flush();
        }
    }
        writer.close();
    }
}
