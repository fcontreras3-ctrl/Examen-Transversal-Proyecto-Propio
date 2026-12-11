package cl.duoc.amestris.registro_transmutaciones_amestris.controller;

import cl.duoc.amestris.registro_transmutaciones_amestris.dao.AlquimistaDAO;
import cl.duoc.amestris.registro_transmutaciones_amestris.dao.AlquimistaDAOImpl;
import cl.duoc.amestris.registro_transmutaciones_amestris.dao.OperacionAlquimicaDAO;
import cl.duoc.amestris.registro_transmutaciones_amestris.dao.OperacionAlquimicaDAOImpl;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.Locale;

public class MainController {


    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
