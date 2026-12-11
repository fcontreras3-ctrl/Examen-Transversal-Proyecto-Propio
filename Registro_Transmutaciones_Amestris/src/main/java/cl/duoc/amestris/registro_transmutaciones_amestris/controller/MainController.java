package cl.duoc.amestris.registro_transmutaciones_amestris.controller;

import cl.duoc.amestris.registro_transmutaciones_amestris.dao.AlquimistaDAO;
import cl.duoc.amestris.registro_transmutaciones_amestris.dao.AlquimistaDAOImpl;
import cl.duoc.amestris.registro_transmutaciones_amestris.dao.OperacionAlquimicaDAO;
import cl.duoc.amestris.registro_transmutaciones_amestris.dao.OperacionAlquimicaDAOImpl;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.Locale;

public class MainController {

    private final AlquimistaDAO dao = new AlquimistaDAOImpl();
    private final OperacionAlquimicaDAO dao1 = new OperacionAlquimicaDAOImpl();

    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
