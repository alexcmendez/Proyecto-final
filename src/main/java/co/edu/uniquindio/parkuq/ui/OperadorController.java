package co.edu.uniquindio.parkuq.ui;

import co.edu.uniquindio.parkuq.Sesion;
import co.edu.uniquindio.parkuq.enums.TipoVehiculo;
import co.edu.uniquindio.parkuq.exceptions.NoHayEspaciosException;
import co.edu.uniquindio.parkuq.exceptions.PlacaDuplicadaException;
import co.edu.uniquindio.parkuq.exceptions.VehiculoNoEncontradoException;
import co.edu.uniquindio.parkuq.model.EspacioParqueadero;
import co.edu.uniquindio.parkuq.model.Vehiculo;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class OperadorController {

    @FXML private Label lblUsuario;

    @FXML private TextField txtPlacaIngreso;
    @FXML private ComboBox<TipoVehiculo> cmbTipoVehiculo;
    @FXML private TextField txtNombreConductor;
    @FXML private TextField txtIdentificacionConductor;
    @FXML private Label lblResultadoIngreso;

    @FXML private TextField txtPlacaSalida;
    @FXML private Label lblResultadoSalida;

    @FXML private TableView<Vehiculo> tablaVehiculos;
    @FXML private TableColumn<Vehiculo, String> colPlaca;
    @FXML private TableColumn<Vehiculo, String> colTipo;
    @FXML private TableColumn<Vehiculo, String> colConductor;
    @FXML private TableColumn<Vehiculo, String> colEspacio;
    @FXML private TableColumn<Vehiculo, String> colHoraIngreso;

    @FXML private TableView<EspacioParqueadero> tablaEspacios;
    @FXML private TableColumn<EspacioParqueadero, String> colCodigo;
    @FXML private TableColumn<EspacioParqueadero, String> colTipoEspacio;
    @FXML private TableColumn<EspacioParqueadero, String> colEstadoEspacio;

    @FXML private TextArea txtReporte;

    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @FXML
    public void initialize() {
        lblUsuario.setText("Operador: " + Sesion.usuarioActual.getNombre());
        cmbTipoVehiculo.setItems(FXCollections.observableArrayList(TipoVehiculo.values()));
        cmbTipoVehiculo.setValue(TipoVehiculo.CARRO);
        configurarColumnas();
        actualizarTablaVehiculos();
        actualizarTablaEspacios();
    }

    private void configurarColumnas() {
        colPlaca.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getPlaca()));
        colTipo.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTipoVehiculo().toString()));
        colConductor.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getNombreConductor()));
        colEspacio.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getEspacioAsignado()));
        colHoraIngreso.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getHoraIngreso().format(formato)));

        colCodigo.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getCodigo()));
        colTipoEspacio.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTipoEspacio().toString()));
        colEstadoEspacio.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getEstado().toString()));
    }

    @FXML
    private void registrarIngreso() {
        String placa = txtPlacaIngreso.getText().trim().toUpperCase();
        TipoVehiculo tipo = cmbTipoVehiculo.getValue();
        String conductor = txtNombreConductor.getText().trim();
        String identificacion = txtIdentificacionConductor.getText().trim();

        if (placa.isEmpty() || conductor.isEmpty() || identificacion.isEmpty()) {
            mostrarError(lblResultadoIngreso, "Por favor complete todos los campos.");
            return;
        }

        try {
            Vehiculo vehiculo = Sesion.parqueadero.registrarIngreso(placa, tipo, conductor, identificacion);
            mostrarExito(lblResultadoIngreso,
                    "Vehículo " + placa + " registrado en espacio " + vehiculo.getEspacioAsignado() + ".");
            limpiarFormularioIngreso();
            actualizarTablaVehiculos();
            actualizarTablaEspacios();
        } catch (PlacaDuplicadaException | NoHayEspaciosException e) {
            mostrarError(lblResultadoIngreso, e.getMessage());
        }
    }

    @FXML
    private void registrarSalida() {
        String placa = txtPlacaSalida.getText().trim().toUpperCase();

        if (placa.isEmpty()) {
            mostrarError(lblResultadoSalida, "Ingrese la placa del vehículo.");
            return;
        }

        try {
            double total = Sesion.parqueadero.registrarSalida(placa);
            mostrarExito(lblResultadoSalida,
                    String.format("Salida registrada. Total a pagar: $%,.0f", total));
            txtPlacaSalida.clear();
            actualizarTablaVehiculos();
            actualizarTablaEspacios();
        } catch (VehiculoNoEncontradoException e) {
            mostrarError(lblResultadoSalida, e.getMessage());
        }
    }

    @FXML
    private void actualizarTablaVehiculos() {
        tablaVehiculos.setItems(FXCollections.observableArrayList(Sesion.parqueadero.getVehiculosActivos()));
    }

    @FXML
    private void actualizarTablaEspacios() {
        tablaEspacios.setItems(FXCollections.observableArrayList(Sesion.parqueadero.getEspacios()));
    }

    @FXML
    private void generarReporte() {
        txtReporte.setText(Sesion.parqueadero.generarReporte());
    }

    @FXML
    private void cerrarSesion() {
        try {
            Sesion.usuarioActual = null;
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/co/edu/uniquindio/parkuq/login-view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) lblUsuario.getScene().getWindow();
            stage.setScene(new Scene(root, 450, 400));
            stage.setTitle("PARKUQ - Sistema de Gestión de Parqueadero");
            stage.setResizable(false);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void limpiarFormularioIngreso() {
        txtPlacaIngreso.clear();
        txtNombreConductor.clear();
        txtIdentificacionConductor.clear();
        cmbTipoVehiculo.setValue(TipoVehiculo.CARRO);
    }

    private void mostrarExito(Label label, String mensaje) {
        label.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");
        label.setText(mensaje);
    }

    private void mostrarError(Label label, String mensaje) {
        label.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
        label.setText(mensaje);
    }
}
