package cl.duoc.amestris.registro_transmutaciones_amestris;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("Alquimista.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 860, 450);
        stage.setTitle("Registro de Transmutaciones - Amestris");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
