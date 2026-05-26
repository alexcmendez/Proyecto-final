package co.edu.uniquindio.parkuq.model;

import co.edu.uniquindio.parkuq.enums.Rol;
import co.edu.uniquindio.parkuq.enums.TipoUsuario;

public class Usuario {

    private String nombre;
    private String identificacion;
    private TipoUsuario tipoUsuario;
    private Rol rol;
    private String contrasena;

    public Usuario(String nombre, String identificacion, TipoUsuario tipoUsuario, Rol rol, String contrasena) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.tipoUsuario = tipoUsuario;
        this.rol = rol;
        this.contrasena = contrasena;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    @Override
    public String toString() {
        return nombre + " - " + tipoUsuario + " - " + rol;
    }
}
