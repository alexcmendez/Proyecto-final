package co.edu.uniquindio.parkuq.ui;

import co.edu.uniquindio.parkuq.Sesion;
import co.edu.uniquindio.parkuq.enums.EstadoEspacio;
import co.edu.uniquindio.parkuq.enums.Rol;
import co.edu.uniquindio.parkuq.enums.TipoEspacio;
import co.edu.uniquindio.parkuq.enums.TipoUsuario;
import co.edu.uniquindio.parkuq.enums.TipoVehiculo;
import co.edu.uniquindio.parkuq.model.EspacioParqueadero;
import co.edu.uniquindio.parkuq.model.Tarifa;
import co.edu.uniquindio.parkuq.model.Usuario;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class AdminController {

    @FXML private Label lblUsuario;

    @FXML private TextField txtCodigoEspacio;
    @FXML private ComboBox<TipoEspacio> cmbTipoEspacio;
    @FXML private Label lblResultadoEspacio;
    @FXML private TableView<EspacioParqueadero> tablaEspacios;
    @FXML private TableColumn<EspacioParqueadero, String> colCodigo;
    @FXML private TableColumn<EspacioParqueadero, String> colTipoEspacio;
    @FXML private TableColumn<EspacioParqueadero, String> colEstado;
    @FXML private TableColumn<EspacioParqueadero, String> colVehiculo;

    @FXML private TextField txtTarifaCarro;
    @FXML private TextField txtDescuentoCarro;
    @FXML private TextField txtTarifaMoto;
    @FXML private TextField txtDescuentoMoto;
    @FXML private TextField txtTarifaBici;
    @FXML private TextField txtDescuentoBici;
    @FXML private Label lblResultadoTarifa;

    @FXML private TextField txtNombreUsuario;
    @FXML private TextField txtIdentificacionUsuario;
    @FXML private ComboBox<TipoUsuario> cmbTipoUsuario;
    @FXML private ComboBox<Rol> cmbRolUsuario;
    @FXML private TextField txtContrasenaUsuario;
    @FXML private Label lblResultadoUsuario;
    @FXML private TableView<Usuario> tablaUsuarios;
    @FXML private TableColumn<Usuario, String> colNombre;
    @FXML private TableColumn<Usuario, String> colIdentificacion;
    @FXML private TableColumn<Usuario, String> colTipoUsuario;
    @FXML private TableColumn<Usuario, String> colRol;

    @FXML
    public void initialize() {
        lblUsuario.setText("Administrador: " + Sesion.usuarioActual.getNombre());

        cmbTipoEspacio.setItems(FXCollections.observableArrayList(TipoEspacio.values()));
        cmbTipoEspacio.setValue(TipoEspacio.CARRO);

        cmbTipoUsuario.setItems(FXCollections.observableArrayList(TipoUsuario.values()));
        cmbTipoUsuario.setValue(TipoUsuario.VISITANTE);

        cmbRolUsuario.setItems(FXCollections.observableArrayList(Rol.values()));
        cmbRolUsuario.setValue(Rol.OPERADOR);

        configurarColumnasEspacios();
        configurarColumnasUsuarios();
        cargarTarifasActuales();
        actualizarTablaEspacios();
        actualizarTablaUsuarios();
    }

    private void configurarColumnasEspacios() {
        colCodigo.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getCodigo()));
        colTipoEspacio.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTipoEspacio().toString()));
        colEstado.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getEstado().toString()));
        colVehiculo.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getPlacaVehiculo()));
    }

    private void configurarColumnasUsuarios() {
        colNombre.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getNombre()));
        colIdentificacion.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getIdentificacion()));
        colTipoUsuario.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTipoUsuario().toString()));
        colRol.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getRol().toString()));
    }

    private void cargarTarifasActuales() {
        Tarifa carro = Sesion.parqueadero.getTarifaPorTipo(TipoVehiculo.CARRO);
        Tarifa moto = Sesion.parqueadero.getTarifaPorTipo(TipoVehiculo.MOTOCICLETA);
        Tarifa bici = Sesion.parqueadero.getTarifaPorTipo(TipoVehiculo.BICICLETA);

        txtTarifaCarro.setText(String.valueOf((int) carro.getValorPorHora()));
        txtDescuentoCarro.setText(String.valueOf((int) carro.getDescuento()));
        txtTarifaMoto.setText(String.valueOf((int) moto.getValorPorHora()));
        txtDescuentoMoto.setText(String.valueOf((int) moto.getDescuento()));
        txtTarifaBici.setText(String.valueOf((int) bici.getValorPorHora()));
        txtDescuentoBici.setText(String.valueOf((int) bici.getDescuento()));
    }

    @FXML
    private void agregarEspacio() {
        String codigo = txtCodigoEspacio.getText().trim().toUpperCase();
        TipoEspacio tipo = cmbTipoEspacio.getValue();

        if (codigo.isEmpty()) {
            mostrarError(lblResultadoEspacio, "Ingrese el código del espacio.");
            return;
        }

        Sesion.parqueadero.agregarEspacio(codigo, tipo);
        mostrarExito(lblResultadoEspacio, "Espacio " + codigo + " agregado correctamente.");
        txtCodigoEspacio.clear();
        actualizarTablaEspacios();
    }

    @FXML
    private void deshabilitarEspacio() {
        EspacioParqueadero seleccionado = tablaEspacios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError(lblResultadoEspacio, "Seleccione un espacio de la tabla.");
            return;
        }
        if (seleccionado.getEstado() == EstadoEspacio.OCUPADO) {
            mostrarError(lblResultadoEspacio, "No se puede deshabilitar un espacio ocupado.");
            return;
        }
        Sesion.parqueadero.modificarEstadoEspacio(seleccionado.getCodigo(), EstadoEspacio.FUERA_DE_SERVICIO);
        mostrarExito(lblResultadoEspacio, "Espacio " + seleccionado.getCodigo() + " deshabilitado.");
        actualizarTablaEspacios();
    }

    @FXML
    private void habilitarEspacio() {
        EspacioParqueadero seleccionado = tablaEspacios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError(lblResultadoEspacio, "Seleccione un espacio de la tabla.");
            return;
        }
        if (seleccionado.getEstado() == EstadoEspacio.OCUPADO) {
            mostrarError(lblResultadoEspacio, "No se puede habilitar un espacio que está ocupado.");
            return;
        }
        Sesion.parqueadero.modificarEstadoEspacio(seleccionado.getCodigo(), EstadoEspacio.DISPONIBLE);
        mostrarExito(lblResultadoEspacio, "Espacio " + seleccionado.getCodigo() + " habilitado.");
        actualizarTablaEspacios();
    }

    @FXML
    private void actualizarTablaEspacios() {
        tablaEspacios.setItems(FXCollections.observableArrayList(Sesion.parqueadero.getEspacios()));
    }

    @FXML
    private void guardarTarifas() {
        try {
            double valorCarro = Double.parseDouble(txtTarifaCarro.getText().trim());
            double descCarro = Double.parseDouble(txtDescuentoCarro.getText().trim());
            double valorMoto = Double.parseDouble(txtTarifaMoto.getText().trim());
            double descMoto = Double.parseDouble(txtDescuentoMoto.getText().trim());
            double valorBici = Double.parseDouble(txtTarifaBici.getText().trim());
            double descBici = Double.parseDouble(txtDescuentoBici.getText().trim());

            Sesion.parqueadero.actualizarTarifa(TipoVehiculo.CARRO, valorCarro, descCarro);
            Sesion.parqueadero.actualizarTarifa(TipoVehiculo.MOTOCICLETA, valorMoto, descMoto);
            Sesion.parqueadero.actualizarTarifa(TipoVehiculo.BICICLETA, valorBici, descBici);

            mostrarExito(lblResultadoTarifa, "Tarifas actualizadas correctamente.");
        } catch (NumberFormatException e) {
            mostrarError(lblResultadoTarifa, "Ingrese valores numéricos válidos.");
        }
    }

    @FXML
    private void agregarUsuario() {
        String nombre = txtNombreUsuario.getText().trim();
        String identificacion = txtIdentificacionUsuario.getText().trim();
        TipoUsuario tipoUsuario = cmbTipoUsuario.getValue();
        Rol rol = cmbRolUsuario.getValue();
        String contrasena = txtContrasenaUsuario.getText().trim();

        if (nombre.isEmpty() || identificacion.isEmpty() || contrasena.isEmpty()) {
            mostrarError(lblResultadoUsuario, "Por favor complete todos los campos.");
            return;
        }

        Sesion.parqueadero.agregarUsuario(nombre, identificacion, tipoUsuario, rol, contrasena);
        mostrarExito(lblResultadoUsuario, "Usuario " + nombre + " agregado correctamente.");
        limpiarFormularioUsuario();
        actualizarTablaUsuarios();
    }

    @FXML
    private void actualizarTablaUsuarios() {
        tablaUsuarios.setItems(FXCollections.observableArrayList(Sesion.parqueadero.getUsuarios()));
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

    private void limpiarFormularioUsuario() {
        txtNombreUsuario.clear();
        txtIdentificacionUsuario.clear();
        txtContrasenaUsuario.clear();
        cmbTipoUsuario.setValue(TipoUsuario.VISITANTE);
        cmbRolUsuario.setValue(Rol.OPERADOR);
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
