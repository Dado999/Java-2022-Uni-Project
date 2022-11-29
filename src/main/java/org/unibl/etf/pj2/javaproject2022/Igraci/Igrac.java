package org.unibl.etf.pj2.javaproject2022.Igraci;

import javafx.scene.paint.Color;
import org.unibl.etf.pj2.javaproject2022.figure.Figura;

import java.util.ArrayList;

public class Igrac {

    private ArrayList<Figura> listaFigura = new ArrayList<Figura>();
    private String imeIgraca;
    private Color bojaIgraca;
    private boolean propaoIgrac = false;

    public boolean isPropaoIgrac() {
        return propaoIgrac;
    }

    public Igrac(String imeIgraca, Color boja)
    {
        this.imeIgraca = imeIgraca;
        this.bojaIgraca = boja;
    }
    public void dodajFiguru(Figura a)
    {
        listaFigura.add(a);
    }

    public ArrayList<Figura> getListaFigura() {
        return listaFigura;
    }

    public Color getBojaIgraca() {
        return bojaIgraca;
    }

    public String getImeIgraca() {
        return imeIgraca;
    }

    public Integer brojUspjesnihFigura()
    {
        Integer br=0;
        for (Figura figura: this.getListaFigura()) {
            if(figura.isZavrsilaIgru()) br++;
        }
        return br;
    }
}
