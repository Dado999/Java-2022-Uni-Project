package org.unibl.etf.pj2.javaproject2022;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PodesavanjeIgreController {

    private int brojIgracaInt;

    private int velicinaMatriceInt;

    private String filePath= "C:\\Users\\damir\\OneDrive\\Desktop\\JavaProject2022\\src\\main\\resources\\org\\unibl\\etf\\pj2\\javaproject2022\\Podesavanja.txt";

    public int getBrojIgracaInt() {
        return brojIgracaInt;
    }

    public int getVelicinaMatriceInt() {
        return velicinaMatriceInt;
    }
    PodesavanjeIgreController() throws NevalidanBrojIgracaException, IOException, NevalidnaVelicinaMatriceException {
        provjeriParametre();
    }
    public void provjeriParametre() throws IOException, NevalidanBrojIgracaException, NevalidnaVelicinaMatriceException {
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line ="";
        line = br.readLine();
        line = line.replaceAll("[^0-9]", "");
        int brojIgraca = Integer.parseInt(line);
        if(brojIgraca < 2 || brojIgraca > 4) throw new NevalidanBrojIgracaException("Broj igraca mora biti izmedju 2-4");
        else this.brojIgracaInt = brojIgraca;
        line = br.readLine();
        line = line.replaceAll("[^0-9]", "");
        int velicinaMatrice = Integer.parseInt(line);
        if(velicinaMatrice < 7 || velicinaMatrice > 10 ) throw new NevalidnaVelicinaMatriceException("Velicina matrice mora biti izmedju 7-10");
        else this.velicinaMatriceInt=velicinaMatrice;
    }
}