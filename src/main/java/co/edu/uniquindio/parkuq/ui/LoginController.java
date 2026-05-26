package co.edu.uniquindio.parkuq.ui;

import co.edu.uniquindio.parkuq.Sesion;
import co.edu.uniquindio.parkuq.enums.Rol;
import co.edu.uniquindio.parkuq.model.Usuario;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField txtIdentificacion;

    @FXML
    private PasswordField txtContrasena;

    @FXML
    private Label lblError;

    @FXML
    private void iniciarSesion() {
        String identificacion = txtIdentificacion.getText().trim();
        String contrasena = txtContrasena.getText().trim();

        if (identificacion.isEmpty() || contrasena.isEmpty()) {
            lblError.setText("Por favor complete todos los campos.");
            return;
        }

        Usuario usuario = Sesion.parqueadero.login(identificacion, contrasena);

        if (usuario == null) {
            lblError.setText("Identificación o contraseña incorrectos.");
            txtContrasena.clear();
            return;
        }

        Sesion.usuarioActual = usuario;

        try {
            if (usuario.getRol() == Rol.ADMINISTRADOR) {
                cargarVista("admin-view.fxml", "PARKUQ - Administrador: " + usuario.getNombre(), 900, 650);
            } else {
                cargarVista("operador-view.fxml", "PARKUQ - Operador: " + usuario.getNombre(), 950, 700);
            }
        } catch (IOException e) {
            lblError.setText("Error al cargar la vista principal.");
            e.printStackTrace();
        }
    }

    private void cargarVista(String fxmlArchivo, String titulo, double ancho, double alto) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/co/edu/uniquindio/parkuq/" + fxmlArchivo));
        Parent root = loader.load();
        Stage stage = (Stage) txtIdentificacion.getScene().getWindow();
        stage.setScene(new Scene(root, ancho, alto));
        stage.setTitle(titulo);
        stage.setResizable(true);
    }
}
