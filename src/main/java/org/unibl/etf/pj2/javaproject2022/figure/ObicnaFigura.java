package org.unibl.etf.pj2.javaproject2022.figure;

import javafx.scene.paint.Color;

public class ObicnaFigura extends Figura{

    public ObicnaFigura(Color boja) {
        super(boja);
        setSuperBrzaFigura(false);
        setLetecaFigura(false);
    }
}
