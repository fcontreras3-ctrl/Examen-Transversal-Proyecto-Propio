package cl.duoc.amestris.registro_transmutaciones_amestris.controller;

import cl.duoc.amestris.registro_transmutaciones_amestris.dao.AlquimistaDAO;
import cl.duoc.amestris.registro_transmutaciones_amestris.dao.AlquimistaDAOImpl;
import cl.duoc.amestris.registro_transmutaciones_amestris.dao.ValidAmestrisException;
import cl.duoc.amestris.registro_transmutaciones_amestris.model.Alquimista;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class AlquimistaController {

    public static ObservableList<Alquimista> alquimistas = FXCollections.observableArrayList();
    private static int numAlquimista = 1;

    private final AlquimistaDAO alquimistaDAO = new AlquimistaDAOImpl();
    private Alquimista alquimistaEnEdicion = null;

    @FXML
    private TextField txtNombreAlquimista;
    @FXML
    private ComboBox<String> cbRango;
    @FXML
    private Button btnRegistrarAlquimista;
    @FXML
    private TableView<Alquimista> tablaAlquimistas;
    @FXML
    private TableColumn<Alquimista, String> colCodigoAlquimista;
    @FXML
    private TableColumn<Alquimista, String> colNombreAlquimista;
    @FXML
    private TableColumn<Alquimista, String> colRango;
    @FXML
    private Label lblMensajeAlquimista;

    @FXML
    public void initialize() {
        cbRango.setItems(FXCollections.observableArrayList(Alquimista.RANGOS_VALIDOS));

        colCodigoAlquimista.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigoAlquimista()));
        colNombreAlquimista.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombreCompleto()));
        colRango.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getRango()));

        tablaAlquimistas.setItems(alquimistas);
        cargarAlquimistas();
    }

    private void cargarAlquimistas() {
        try {
            List<Alquimista> listaBD = alquimistaDAO.obtenerTodos();
            alquimistas.setAll(listaBD);

            int maxNumero = 0;
            for (Alquimista a : listaBD) {
                String codigo = a.getCodigoAlquimista();
                if (codigo != null && codigo.startsWith("ALM-") && codigo.length() == 8) {
                    try {
                        int n = Integer.parseInt(codigo.substring(4));
                        if (n > maxNumero) {
                            maxNumero = n;
                        }
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
            numAlquimista = maxNumero + 1;
        } catch (ValidAmestrisException e) {
            lblMensajeAlquimista.setText(e.getMessage());
        }
    }

    @FXML
    private void onEditarAlquimista() {
        Alquimista seleccionado = tablaAlquimistas.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            lblMensajeAlquimista.setText("Selecciona un alquimista de la tabla.");
            return;
        }
        alquimistaEnEdicion = seleccionado;
        txtNombreAlquimista.setText(seleccionado.getNombreCompleto());
        cbRango.setValue(seleccionado.getRango());
        btnRegistrarAlquimista.setText("Guardar");
        lblMensajeAlquimista.setText("Editando alquimista: " + seleccionado.getCodigoAlquimista());
    }

    @FXML
    private void onRegistrarAlquimista() {
        try {
            if (alquimistaEnEdicion != null) {
                String codigo = alquimistaEnEdicion.getCodigoAlquimista();
                Alquimista actualizado = new Alquimista(codigo, txtNombreAlquimista.getText(), cbRango.getValue());
                alquimistaDAO.actualizar(actualizado);

                int idx = alquimistas.indexOf(alquimistaEnEdicion);
                if (idx >= 0) {
                    alquimistas.set(idx, actualizado);
                }

                onCancelarAlquimista();
                lblMensajeAlquimista.setText("Alquimista actualizado: " + codigo);
            } else {
                String codigo = String.format("ALM-%04d", numAlquimista);
                Alquimista a = new Alquimista(codigo, txtNombreAlquimista.getText(), cbRango.getValue());
                alquimistaDAO.insertar(a);
                alquimistas.add(a);
                numAlquimista++;

                onCancelarAlquimista();
                lblMensajeAlquimista.setText("Alquimista registrado: " + codigo);
            }
        } catch (IllegalArgumentException | ValidAmestrisException e) {
            lblMensajeAlquimista.setText(e.getMessage());
        }
    }

    @FXML
    private void onCancelarAlquimista() {
        alquimistaEnEdicion = null;
        txtNombreAlquimista.clear();
        cbRango.setValue(null);
        btnRegistrarAlquimista.setText("Registrar");
        lblMensajeAlquimista.setText("");
    }

    @FXML
    private void onEliminarAlquimista() {
        Alquimista seleccionado = tablaAlquimistas.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            lblMensajeAlquimista.setText("Selecciona un alquimista de la tabla.");
            return;
        }
        try {
            alquimistaDAO.eliminar(seleccionado.getCodigoAlquimista());
            if (seleccionado.equals(alquimistaEnEdicion)) {
                onCancelarAlquimista();
            }
            alquimistas.remove(seleccionado);
            lblMensajeAlquimista.setText("Alquimista eliminado.");
        } catch (ValidAmestrisException e) {
            lblMensajeAlquimista.setText(e.getMessage());
        }
    }

    @FXML
    private void irAOperaciones(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/cl/duoc/amestris/registro_transmutaciones_amestris/Operaciones.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.sizeToScene();
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            lblMensajeAlquimista.setText("Error al cargar Operaciones.fxml");
        }
    }
}