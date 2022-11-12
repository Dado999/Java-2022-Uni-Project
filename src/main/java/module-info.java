module org.unibl.etf.pj2.javaproject2022 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.unibl.etf.pj2.javaproject2022 to javafx.fxml;
    exports org.unibl.etf.pj2.javaproject2022;
}