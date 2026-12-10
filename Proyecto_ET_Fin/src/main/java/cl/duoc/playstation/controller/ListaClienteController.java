package cl.duoc.playstation.controller;

import cl.duoc.playstation.dao.ArtefactoPlay;
import cl.duoc.playstation.dao.ArtefactoPlayDAOImpl;
import cl.duoc.playstation.dao.PersistenciaException;
import cl.duoc.playstation.model.DispositivoPlayStation;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class ListaClienteController {

    @FXML private TableView<DispositivoPlayStation> tablaClientes;
    @FXML private TableColumn<DispositivoPlayStation, Integer> colId;
    @FXML private TableColumn<DispositivoPlayStation, String> colTipo;
    @FXML private TableColumn<DispositivoPlayStation, String> colModelo;
    @FXML private TableColumn<DispositivoPlayStation, String> colNombre;
    @FXML private TableColumn<DispositivoPlayStation, Integer> colAnio;
    @FXML private TableColumn<DispositivoPlayStation, Double> colCosto;
    @FXML private TextField txtNombreEditar;
    @FXML private Label lblMensaje;

    private final ArtefactoPlay dao = new ArtefactoPlayDAOImpl();
    private final ObservableList<DispositivoPlayStation> listaObservable = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTipo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getTipo()));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("nombreModelo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        colAnio.setCellValueFactory(new PropertyValueFactory<>("anioFabricacion"));
        colCosto.setCellValueFactory(cell -> new SimpleDoubleProperty(cell.getValue().calcularCostoMantencion()).asObject());

        cargarDatos();

        tablaClientes.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtNombreEditar.setText(newSelection.getCliente());
            } else {
                txtNombreEditar.clear();
            }
        });
    }
    public void cargarDatos() {
        try {
            listaObservable.setAll(dao.obtenerTodos());
            tablaClientes.setItems(listaObservable);
        } catch (PersistenciaException e) {
            mostrarMensaje(e.getMessage(), true);
        }
    }
    @FXML
    private void handleModificar() {
        DispositivoPlayStation seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un dispositivo de la tabla para modificar el cliente.", true);
            return;
        }

        try {
            seleccionado.setCliente(txtNombreEditar.getText());
            dao.actualizar(seleccionado);
            cargarDatos();
            mostrarMensaje("Cliente del dispositivo actualizado con éxito.", false);
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarMensaje(e.getMessage(), true);
        }
    }
    @FXML
    private void handleEliminar() {
        DispositivoPlayStation seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un dispositivo de la tabla para eliminar.", true);
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar eliminación");
        alert.setHeaderText(null);
        alert.setContentText("¿Está seguro de eliminar el dispositivo '" + seleccionado.getNombreModelo()
                + "' del cliente '" + seleccionado.getCliente() + "'?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                dao.eliminar(seleccionado.getId());
                cargarDatos();
                txtNombreEditar.clear();
                mostrarMensaje("Dispositivo eliminado con éxito de PlayStation Care.", false);
            } catch (PersistenciaException e) {
                mostrarMensaje(e.getMessage(), true);
            }
        }
    }
    private void mostrarMensaje(String texto, boolean esError) {
        if (lblMensaje != null) {
            lblMensaje.setStyle(esError
                    ? "-fx-text-fill: #DC2626; -fx-font-weight: bold;"
                    : "-fx-text-fill: #0070D1; -fx-font-weight: bold;");
            lblMensaje.setText(texto);
        }
    }
    @FXML
    private void handleAbrirNuevoCliente(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/playstation/view/nuevocliente.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("PlayStation Care - Registrar Dispositivo");
            stage.show();
        } catch (IOException e) {
            mostrarMensaje("No se pudo abrir la ventana de registro.", true);
            e.printStackTrace();
        }
    }

    @FXML
    private void handleSalir() {
        System.exit(0);
    }
}
