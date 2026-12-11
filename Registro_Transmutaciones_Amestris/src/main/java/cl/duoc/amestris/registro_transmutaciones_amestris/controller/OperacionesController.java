package cl.duoc.amestris.registro_transmutaciones_amestris.controller;

import cl.duoc.amestris.registro_transmutaciones_amestris.dao.AlquimistaDAO;
import cl.duoc.amestris.registro_transmutaciones_amestris.dao.AlquimistaDAOImpl;
import cl.duoc.amestris.registro_transmutaciones_amestris.dao.OperacionAlquimicaDAO;
import cl.duoc.amestris.registro_transmutaciones_amestris.dao.OperacionAlquimicaDAOImpl;
import cl.duoc.amestris.registro_transmutaciones_amestris.dao.ValidAmestrisException;
import cl.duoc.amestris.registro_transmutaciones_amestris.model.Alquimista;
import cl.duoc.amestris.registro_transmutaciones_amestris.model.GrabadoCirculo;
import cl.duoc.amestris.registro_transmutaciones_amestris.model.OperacionAlquimica;
import cl.duoc.amestris.registro_transmutaciones_amestris.model.TransmutacionMaterial;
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
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class OperacionesController {

    private static final ObservableList<OperacionAlquimica> operaciones = FXCollections.observableArrayList();
    private static int numOperacion = 1;

    private final OperacionAlquimicaDAO operacionDAO = new OperacionAlquimicaDAOImpl();
    private final AlquimistaDAO alquimistaDAO = new AlquimistaDAOImpl();
    private OperacionAlquimica operacionEnEdicion = null;

    @FXML
    private ComboBox<String> cbTipoOperacion;
    @FXML
    private ComboBox<Alquimista> cbAlquimistaOperacion;
    @FXML
    private ComboBox<String> cbUbicacion;
    @FXML
    private TextField txtEstabilidad;
    @FXML
    private ComboBox<String> cbProcesoOperacion;

    @FXML
    private TitledPane panelTransmutacion;
    @FXML
    private TextField txtNombreTransmutacion;
    @FXML
    private TextField txtMasaKg;
    @FXML
    private CheckBox chkCambioEstado;
    @FXML
    private ComboBox<String> cbEstadoFisico;

    @FXML
    private TitledPane panelGrabado;
    @FXML
    private TextField txtComplejidad;
    @FXML
    private ComboBox<String> cbMaterialidad;

    @FXML
    private Button btnRegistrarOperacion;
    @FXML
    private TableView<OperacionAlquimica> tablaOperaciones;
    @FXML
    private TableColumn<OperacionAlquimica, String> colCodigoOperacion;
    @FXML
    private TableColumn<OperacionAlquimica, String> colTipoOperacion;
    @FXML
    private TableColumn<OperacionAlquimica, String> colAlquimistaOperacion;
    @FXML
    private TableColumn<OperacionAlquimica, String> colUbicacionOperacion;
    @FXML
    private TableColumn<OperacionAlquimica, String> colEstabilidadOperacion;
    @FXML
    private TableColumn<OperacionAlquimica, String> colMaterialOperacion;
    @FXML
    private TableColumn<OperacionAlquimica, String> colProcesoOperacion;
    @FXML
    private TableColumn<OperacionAlquimica, String> colValorBaseOperacion;
    @FXML
    private TableColumn<OperacionAlquimica, String> colEquivalenteOperacion;
    @FXML
    private Label lblMensajeOperacion;

    @FXML
    public void initialize() {
        cbTipoOperacion.setItems(FXCollections.observableArrayList(TransmutacionMaterial.TIPO, GrabadoCirculo.TIPO));
        cbUbicacion.setItems(FXCollections.observableArrayList(OperacionAlquimica.UBICACIONES_VALIDAS));
        cbProcesoOperacion.setItems(FXCollections.observableArrayList(OperacionAlquimica.PROCESOS_VALIDOS));
        cbProcesoOperacion.setValue("Solicitada");
        cbEstadoFisico.setItems(FXCollections.observableArrayList(TransmutacionMaterial.ESTADOS_FISICOS));
        cbMaterialidad.setItems(FXCollections.observableArrayList(GrabadoCirculo.MATERIALIDADES_VALIDAS));

        panelTransmutacion.setDisable(true);
        panelGrabado.setDisable(true);

        cbTipoOperacion.setOnAction(e -> {
            String tipo = cbTipoOperacion.getValue();
            panelTransmutacion.setDisable(tipo == null || !tipo.equals(TransmutacionMaterial.TIPO));
            panelGrabado.setDisable(tipo == null || !tipo.equals(GrabadoCirculo.TIPO));
        });

        colCodigoOperacion.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigoOperacion()));
        colTipoOperacion.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colAlquimistaOperacion.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAlquimista().getNombreCompleto()));
        colUbicacionOperacion.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getUbicacion()));
        colEstabilidadOperacion.setCellValueFactory(c -> {
            double est = c.getValue().getFactorEstabilidad();
            String texto = (est % 1 == 0) ? String.format("%.0f%%", est) : est + "%";
            return new SimpleStringProperty(texto);
        });
        colMaterialOperacion.setCellValueFactory(c -> {
            if (c.getValue() instanceof TransmutacionMaterial tm) {
                return new SimpleStringProperty(tm.getNombreTransmutacion());
            }
            return new SimpleStringProperty("-");
        });
        colProcesoOperacion.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getProceso()));
        colValorBaseOperacion.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getValorBase())));
        colEquivalenteOperacion.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().calcularEquivalenteEstimado())));

        cargarAlquimistas();
        cbAlquimistaOperacion.setItems(AlquimistaController.alquimistas);

        tablaOperaciones.setItems(operaciones);
        cargarOperaciones();
    }

    private void cargarAlquimistas() {
        try {
            AlquimistaController.alquimistas.setAll(alquimistaDAO.obtenerTodos());
        } catch (ValidAmestrisException e) {
            lblMensajeOperacion.setText(e.getMessage());
        }
    }

    private void cargarOperaciones() {
        try {
            List<OperacionAlquimica> listaBD = operacionDAO.obtenerTodos();
            operaciones.setAll(listaBD);

            int maxNumero = 0;
            for (OperacionAlquimica op : listaBD) {
                String codigo = op.getCodigoOperacion();
                if (codigo != null && codigo.startsWith("ALQ-") && codigo.length() == 9) {
                    try {
                        int n = Integer.parseInt(codigo.substring(6));
                        if (n > maxNumero) {
                            maxNumero = n;
                        }
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
            numOperacion = maxNumero + 1;
        } catch (ValidAmestrisException e) {
            lblMensajeOperacion.setText(e.getMessage());
        }
    }

    @FXML
    private void onEditarOperacion() {
        OperacionAlquimica sel = tablaOperaciones.getSelectionModel().getSelectedItem();
        if (sel == null) {
            lblMensajeOperacion.setText("Selecciona una operacion de la tabla.");
            return;
        }

        operacionEnEdicion = sel;
        cbTipoOperacion.setValue(sel.getTipo());
        panelTransmutacion.setDisable(!sel.getTipo().equals(TransmutacionMaterial.TIPO));
        panelGrabado.setDisable(!sel.getTipo().equals(GrabadoCirculo.TIPO));

        for (Alquimista a : AlquimistaController.alquimistas) {
            if (a.getCodigoAlquimista().equals(sel.getAlquimista().getCodigoAlquimista())) {
                cbAlquimistaOperacion.setValue(a);
                break;
            }
        }

        cbUbicacion.setValue(sel.getUbicacion());
        double est = sel.getFactorEstabilidad();
        txtEstabilidad.setText(est % 1 == 0 ? String.valueOf((int) est) : String.valueOf(est));
        cbProcesoOperacion.setValue(sel.getProceso());

        if (sel instanceof TransmutacionMaterial tm) {
            txtNombreTransmutacion.setText(tm.getNombreTransmutacion());
            txtMasaKg.setText(String.valueOf(tm.getMasaMateriaPrima()));
            chkCambioEstado.setSelected(tm.isCambiaEstado());
            cbEstadoFisico.setValue(tm.getEstadoFisico());
            txtComplejidad.clear();
            cbMaterialidad.setValue(null);
        } else if (sel instanceof GrabadoCirculo gc) {
            txtComplejidad.setText(String.valueOf(gc.getComplejidadCirculo()));
            cbMaterialidad.setValue(gc.getMaterialidadCirculo());
            txtNombreTransmutacion.clear();
            txtMasaKg.clear();
            chkCambioEstado.setSelected(false);
            cbEstadoFisico.setValue(null);
        }

        btnRegistrarOperacion.setText("Guardar");
        lblMensajeOperacion.setText("Editando operacion: " + sel.getCodigoOperacion());
    }

    @FXML
    private void onRegistrarOperacion() {
        if (AlquimistaController.alquimistas.isEmpty()) {
            lblMensajeOperacion.setText("Primero registra al menos un alquimista.");
            return;
        }

        try {
            String tipo = cbTipoOperacion.getValue();
            Alquimista alq = cbAlquimistaOperacion.getValue();
            String ubicacion = cbUbicacion.getValue();

            if (tipo == null) {
                lblMensajeOperacion.setText("Selecciona un tipo de operacion.");
                return;
            }

            double estabilidad = Double.parseDouble(txtEstabilidad.getText().trim());

            String codigo;
            if (operacionEnEdicion != null) {
                codigo = operacionEnEdicion.getCodigoOperacion();
            } else {
                String region = "AM";
                if (ubicacion != null) {
                    if (ubicacion.equals("Central")) region = "CN";
                    else if (ubicacion.equals("Resembool")) region = "RB";
                    else if (ubicacion.equals("Liore")) region = "LR";
                    else if (ubicacion.equals("Briggs")) region = "BR";
                }
                codigo = String.format("ALQ-%s%03d", region, numOperacion);
            }

            OperacionAlquimica op;
            if (tipo.equals(TransmutacionMaterial.TIPO)) {
                String nombre = txtNombreTransmutacion.getText();
                double masa = Double.parseDouble(txtMasaKg.getText().trim());
                boolean cambia = chkCambioEstado.isSelected();
                String estado = cbEstadoFisico.getValue();

                op = new TransmutacionMaterial(codigo, alq, ubicacion, estabilidad, nombre, masa, estado, cambia);
            } else {
                int complejidad = Integer.parseInt(txtComplejidad.getText().trim());
                String materialidad = cbMaterialidad.getValue();
                op = new GrabadoCirculo(codigo, alq, ubicacion, estabilidad, complejidad, materialidad);
            }
            if (cbProcesoOperacion.getValue() != null) {
                op.setProceso(cbProcesoOperacion.getValue());
            } else if (operacionEnEdicion != null) {
                op.setProceso(operacionEnEdicion.getProceso());
            }
            if (operacionEnEdicion != null) {
                operacionDAO.actualizar(op);

                int idx = operaciones.indexOf(operacionEnEdicion);
                if (idx >= 0) {
                    operaciones.set(idx, op);
                }

                onCancelarOperacion();
                lblMensajeOperacion.setText("Actualizada " + codigo + " (Equivalente: " + op.calcularEquivalenteEstimado() + ")");
            } else {
                operacionDAO.insertar(op);
                operaciones.add(op);
                numOperacion++;

                onCancelarOperacion();
                lblMensajeOperacion.setText("Registrada " + codigo + " (Equivalente: " + op.calcularEquivalenteEstimado() + ")");
            }
        } catch (NumberFormatException e) {
            lblMensajeOperacion.setText("Revisa los campos numericos.");
        } catch (IllegalArgumentException | ValidAmestrisException e) {
            lblMensajeOperacion.setText(e.getMessage());
        }
    }

    @FXML
    private void onCancelarOperacion() {
        operacionEnEdicion = null;
        cbTipoOperacion.setValue(null);
        cbAlquimistaOperacion.setValue(null);
        cbUbicacion.setValue(null);
        txtEstabilidad.clear();
        cbProcesoOperacion.setValue("Solicitada");
        txtNombreTransmutacion.clear();
        txtMasaKg.clear();
        chkCambioEstado.setSelected(false);
        cbEstadoFisico.setValue(null);
        txtComplejidad.clear();
        cbMaterialidad.setValue(null);
        panelTransmutacion.setDisable(true);
        panelGrabado.setDisable(true);
        btnRegistrarOperacion.setText("Registrar");
        lblMensajeOperacion.setText("");
    }
    @FXML
    private void onEliminarOperacion() {
        OperacionAlquimica sel = tablaOperaciones.getSelectionModel().getSelectedItem();
        if (sel == null) {
            lblMensajeOperacion.setText("Selecciona una operacion de la tabla.");
            return;
        }
        try {
            operacionDAO.eliminar(sel.getCodigoOperacion());
            if (sel.equals(operacionEnEdicion)) {
                onCancelarOperacion();
            }
            operaciones.remove(sel);
            lblMensajeOperacion.setText("Operacion eliminada.");
        } catch (ValidAmestrisException e) {
            lblMensajeOperacion.setText(e.getMessage());
        }
    }
    @FXML
    private void irAAlquimistas(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/cl/duoc/amestris/registro_transmutaciones_amestris/Alquimista.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.sizeToScene();
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            lblMensajeOperacion.setText("Error al cargar Alquimista.fxml");
        }
    }
}
