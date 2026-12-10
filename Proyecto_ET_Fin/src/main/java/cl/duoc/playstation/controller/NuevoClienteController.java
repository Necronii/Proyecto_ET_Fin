package cl.duoc.playstation.controller;

import cl.duoc.playstation.dao.ArtefactoPlay;
import cl.duoc.playstation.dao.ArtefactoPlayDAOImpl;
import cl.duoc.playstation.dao.PersistenciaException;
import cl.duoc.playstation.model.ConsolaPlayStation;
import cl.duoc.playstation.model.ControlPlayStation;
import cl.duoc.playstation.model.DispositivoPlayStation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;

public class NuevoClienteController {

    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtModelo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtAnio;


    @FXML private VBox boxConsola;
    @FXML private TextField txtEdicion;
    @FXML private TextField txtCapacidadTb;
    @FXML private CheckBox chkLectorDisco;
    @FXML private CheckBox chkGarantia;


    @FXML private VBox boxControl;
    @FXML private TextField txtTipoConexion;
    @FXML private CheckBox chkEdicionPro;

    @FXML private Label lblResultado;

    private final ArtefactoPlay dao = new ArtefactoPlayDAOImpl();

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll(ConsolaPlayStation.TIPO, ControlPlayStation.TIPO);
        cmbTipo.setValue(ConsolaPlayStation.TIPO);
        actualizarCamposPorTipo();

        cmbTipo.setOnAction(e -> actualizarCamposPorTipo());
    }

    private void actualizarCamposPorTipo() {
        boolean esConsola = ConsolaPlayStation.TIPO.equals(cmbTipo.getValue());
        boxConsola.setVisible(esConsola);
        boxConsola.setManaged(esConsola);
        boxControl.setVisible(!esConsola);
        boxControl.setManaged(!esConsola);
    }

    @FXML
    private void handleGuardar(ActionEvent event) {
        try {
            String modelo = txtModelo.getText();
            String cliente = txtNombre.getText();
            int anio = Integer.parseInt(txtAnio.getText().trim());

            DispositivoPlayStation dispositivo;
            if (ConsolaPlayStation.TIPO.equals(cmbTipo.getValue())) {
                String edicion = txtEdicion.getText();
                int capacidadTb = Integer.parseInt(txtCapacidadTb.getText().trim());
                boolean lector = chkLectorDisco.isSelected();
                boolean garantia = chkGarantia.isSelected();
                dispositivo = new ConsolaPlayStation(modelo, cliente, anio, edicion, capacidadTb, lector, garantia);
            } else {
                String conexion = txtTipoConexion.getText();
                boolean pro = chkEdicionPro.isSelected();
                dispositivo = new ControlPlayStation(modelo, cliente, anio, conexion, pro);
            }

            dao.insertar(dispositivo);

            limpiarFormulario();
            lblResultado.setStyle("-fx-text-fill: #0070D1; -fx-font-weight: bold;");
            lblResultado.setText("¡" + dispositivo.getTipo() + " de '" + dispositivo.getCliente() + "' guardado con éxito!");
            txtModelo.requestFocus();

        } catch (NumberFormatException e) {
            lblResultado.setStyle("-fx-text-fill: #DC2626; -fx-font-weight: bold;");
            lblResultado.setText("El año y la capacidad (TB) deben ser números enteros válidos.");
        } catch (IllegalArgumentException e) {
            lblResultado.setStyle("-fx-text-fill: #DC2626; -fx-font-weight: bold;");
            lblResultado.setText(e.getMessage());
        } catch (PersistenciaException e) {
            lblResultado.setStyle("-fx-text-fill: #DC2626; -fx-font-weight: bold;");
            lblResultado.setText(e.getMessage());
        }
    }

    private void limpiarFormulario() {
        txtModelo.clear();
        txtNombre.clear();
        txtAnio.clear();
        txtEdicion.clear();
        txtCapacidadTb.clear();
        chkLectorDisco.setSelected(false);
        chkGarantia.setSelected(false);
        txtTipoConexion.clear();
        chkEdicionPro.setSelected(false);
    }

    @FXML
    private void handleCancelar(ActionEvent event) {
        volverATabla(event);
    }

    private void volverATabla(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/playstation/view/main-view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("PlayStation Care - Gestión de Dispositivos");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}