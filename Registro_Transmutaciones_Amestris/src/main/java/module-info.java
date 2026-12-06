module cl.duoc.amestris.registro_transmutaciones_amestris {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.duoc.amestris.registro_transmutaciones_amestris to javafx.fxml;
    exports cl.duoc.amestris.registro_transmutaciones_amestris;
    exports cl.duoc.amestris.registro_transmutaciones_amestris.controller;
    opens cl.duoc.amestris.registro_transmutaciones_amestris.controller to javafx.fxml;
}