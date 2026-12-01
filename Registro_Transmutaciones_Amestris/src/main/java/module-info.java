module cl.duoc.amestris.registro_transmutaciones_amestris {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.duoc.amestris.registro_transmutaciones_amestris to javafx.fxml;
    exports cl.duoc.amestris.registro_transmutaciones_amestris;
}