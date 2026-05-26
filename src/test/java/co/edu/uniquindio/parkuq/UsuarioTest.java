package co.edu.uniquindio.parkuq;

import co.edu.uniquindio.parkuq.enums.Rol;
import co.edu.uniquindio.parkuq.enums.TipoUsuario;
import co.edu.uniquindio.parkuq.model.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    @Test
    void testCrearUsuarioAdministrador() {
        Usuario usuario = new Usuario("Admin", "admin", TipoUsuario.ADMINISTRATIVO, Rol.ADMINISTRADOR, "admin123");
        assertEquals("Admin", usuario.getNombre());
        assertEquals("admin", usuario.getIdentificacion());
        assertEquals(TipoUsuario.ADMINISTRATIVO, usuario.getTipoUsuario());
        assertEquals(Rol.ADMINISTRADOR, usuario.getRol());
        assertEquals("admin123", usuario.getContrasena());
    }

    @Test
    void testCrearUsuarioOperador() {
        Usuario usuario = new Usuario("Operador", "op1", TipoUsuario.ADMINISTRATIVO, Rol.OPERADOR, "op123");
        assertEquals("Operador", usuario.getNombre());
        assertEquals(Rol.OPERADOR, usuario.getRol());
    }

    @Test
    void testCrearEstudiante() {
        Usuario estudiante = new Usuario("Laura García", "20230001", TipoUsuario.ESTUDIANTE, Rol.OPERADOR, "pass1");
        assertEquals(TipoUsuario.ESTUDIANTE, estudiante.getTipoUsuario());
        assertEquals("Laura García", estudiante.getNombre());
    }

    @Test
    void testCrearDocente() {
        Usuario docente = new Usuario("Prof. Martínez", "77001122", TipoUsuario.DOCENTE, Rol.OPERADOR, "doc123");
        assertEquals(TipoUsuario.DOCENTE, docente.getTipoUsuario());
    }

    @Test
    void testSetterNombre() {
        Usuario usuario = new Usuario("Nombre Viejo", "111", TipoUsuario.VISITANTE, Rol.OPERADOR, "pass");
        usuario.setNombre("Nombre Nuevo");
        assertEquals("Nombre Nuevo", usuario.getNombre());
    }

    @Test
    void testSetterContrasena() {
        Usuario usuario = new Usuario("Juan", "222", TipoUsuario.ESTUDIANTE, Rol.OPERADOR, "vieja");
        usuario.setContrasena("nueva");
        assertEquals("nueva", usuario.getContrasena());
    }

    @Test
    void testToString() {
        Usuario usuario = new Usuario("Carlos", "333", TipoUsuario.DOCENTE, Rol.ADMINISTRADOR, "pass");
        String resultado = usuario.toString();
        assertTrue(resultado.contains("Carlos"));
        assertTrue(resultado.contains("DOCENTE"));
        assertTrue(resultado.contains("ADMINISTRADOR"));
    }
}
