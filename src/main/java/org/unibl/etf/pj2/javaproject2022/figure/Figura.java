package org.unibl.etf.pj2.javaproject2022.figure;

import javafx.scene.paint.Color;

import java.util.ArrayList;

public abstract class Figura {

    private String ime;
    private Color boja;
    private static int brojFigure=0;
    private int brojDijamanata = 0;
    private boolean propala = false;
    private boolean zavrsilaIgru = false;
    private boolean letecaFigura;
    private boolean superBrzaFigura;
    public boolean isLetecaFigura() {
        return letecaFigura;
    }
    public boolean isSuperBrzaFigura() {
        return superBrzaFigura;
    }
    public void setLetecaFigura(boolean letecaFigura) {
        this.letecaFigura = letecaFigura;
    }
    public void setSuperBrzaFigura(boolean superBrzaFigura) {
        this.superBrzaFigura = superBrzaFigura;
    }
    private ArrayList<String> putanja = new ArrayList<String>();
    private ArrayList<String> predjenaPutanja = new ArrayList<String>();

    public ArrayList<String> getPredjenaPutanja() {
        return predjenaPutanja;
    }
    public void setPredjenaPutanja(ArrayList<String> predjenaPutanja) {
        this.predjenaPutanja = predjenaPutanja;
    }
    public ArrayList<String> getPutanja() {
        return putanja;
    }

    public void setPutanja(ArrayList<String> putanja) {
        this.putanja = putanja;
    }

    public Figura(Color boja)
    {
        this.boja = boja;
        this.ime = "Figura " + ++brojFigure;
    }

    public String getIme() {
        return ime;
    }

    public Color getBoja() {
        return boja;
    }

    public int getBrojFigure() {
        return brojFigure;
    }

    public int getBrojDijamanata() {
        return brojDijamanata;
    }

    public boolean isPropala() {
        return propala;
    }

    public boolean isZavrsilaIgru() {
        return zavrsilaIgru;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public void setBoja(Color boja) {
        this.boja = boja;
    }

    public void setBrojFigure(int brojFigure) {
        this.brojFigure = brojFigure;
    }

    public void setBrojDijamanata(int brojDijamanata) {
        this.brojDijamanata = brojDijamanata;
    }

    public void setPropala(boolean propala) {
        this.propala = propala;
    }

    public void setZavrsilaIgru(boolean zavrsilaIgru) {
        this.zavrsilaIgru = zavrsilaIgru;
    }

    public String tipFigure()
    {
        if(isSuperBrzaFigura())  return "Superbrza";
        else if(isLetecaFigura()) return "Lebdeca";
        else return "Obicna";
    }

    public String bojaFigure() {
        String boja = this.getBoja().toString();
        if (boja.equals("0x0000ffff")) return "BLUE";
        else if (boja.equals("0x008000ff")) return "GREEN";
        else if (boja.equals("0xff0000ff")) return "RED";
        else return "YELLOW";
    }
    @Override
    public String toString()
    {
        String finalPutanja = "";
        for (String temp: this.predjenaPutanja) {
            finalPutanja+=temp + ", ";
        }
        return finalPutanja;
    }
}
