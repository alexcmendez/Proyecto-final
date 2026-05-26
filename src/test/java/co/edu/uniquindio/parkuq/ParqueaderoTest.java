package co.edu.uniquindio.parkuq;

import co.edu.uniquindio.parkuq.enums.EstadoEspacio;
import co.edu.uniquindio.parkuq.enums.TipoEspacio;
import co.edu.uniquindio.parkuq.enums.TipoVehiculo;
import co.edu.uniquindio.parkuq.exceptions.NoHayEspaciosException;
import co.edu.uniquindio.parkuq.exceptions.PlacaDuplicadaException;
import co.edu.uniquindio.parkuq.exceptions.VehiculoNoEncontradoException;
import co.edu.uniquindio.parkuq.model.Parqueadero;
import co.edu.uniquindio.parkuq.model.Usuario;
import co.edu.uniquindio.parkuq.model.Vehiculo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParqueaderoTest {

    private Parqueadero parqueadero;

    @BeforeEach
    void setUp() {
        parqueadero = new Parqueadero();
    }

    @Test
    void testRegistrarIngresoExitoso() throws Exception {
        Vehiculo vehiculo = parqueadero.registrarIngreso("ABC123", TipoVehiculo.CARRO, "Juan", "111");
        assertNotNull(vehiculo);
        assertEquals("ABC123", vehiculo.getPlaca());
        assertNotNull(vehiculo.getEspacioAsignado());
        assertEquals(1, parqueadero.getVehiculosActivos().size());
    }

    @Test
    void testRegistrarIngresoPlacaDuplicada() throws Exception {
        parqueadero.registrarIngreso("XYZ999", TipoVehiculo.CARRO, "Juan", "111");
        assertThrows(PlacaDuplicadaException.class, () -> {
            parqueadero.registrarIngreso("XYZ999", TipoVehiculo.CARRO, "Pedro", "222");
        });
    }

    @Test
    void testRegistrarIngresoSinEspacios() throws Exception {
        parqueadero.registrarIngreso("P001", TipoVehiculo.BICICLETA, "Ana", "001");
        parqueadero.registrarIngreso("P002", TipoVehiculo.BICICLETA, "Luis", "002");

        assertThrows(NoHayEspaciosException.class, () -> {
            parqueadero.registrarIngreso("P003", TipoVehiculo.BICICLETA, "María", "003");
        });
    }

    @Test
    void testRegistrarSalidaExitosa() throws Exception {
        parqueadero.registrarIngreso("LMN456", TipoVehiculo.CARRO, "Carlos", "333");
        double total = parqueadero.registrarSalida("LMN456");
        assertTrue(total >= 3000);
        assertEquals(0, parqueadero.getVehiculosActivos().size());
    }

    @Test
    void testRegistrarSalidaVehiculoNoExiste() {
        assertThrows(VehiculoNoEncontradoException.class, () -> {
            parqueadero.registrarSalida("NOEXISTE");
        });
    }

    @Test
    void testEspacioSeLibetraAlRegistrarSalida() throws Exception {
        int espaciosAntes = parqueadero.getEspaciosDisponibles().size();
        parqueadero.registrarIngreso("QRS789", TipoVehiculo.CARRO, "Paula", "444");
        assertEquals(espaciosAntes - 1, parqueadero.getEspaciosDisponibles().size());
        parqueadero.registrarSalida("QRS789");
        assertEquals(espaciosAntes, parqueadero.getEspaciosDisponibles().size());
    }

    @Test
    void testLoginCorrecto() {
        Usuario usuario = parqueadero.login("admin", "admin123");
        assertNotNull(usuario);
        assertEquals("Administrador", usuario.getNombre());
    }

    @Test
    void testLoginIncorrecto() {
        Usuario usuario = parqueadero.login("admin", "wrongpass");
        assertNull(usuario);
    }

    @Test
    void testAgregarEspacio() {
        int cantidadAntes = parqueadero.getEspacios().size();
        parqueadero.agregarEspacio("C-099", TipoEspacio.CARRO);
        assertEquals(cantidadAntes + 1, parqueadero.getEspacios().size());
    }

    @Test
    void testModificarEstadoEspacio() {
        parqueadero.modificarEstadoEspacio("C-001", EstadoEspacio.FUERA_DE_SERVICIO);
        parqueadero.getEspacios().stream()
                .filter(e -> e.getCodigo().equals("C-001"))
                .findFirst()
                .ifPresent(e -> assertEquals(EstadoEspacio.FUERA_DE_SERVICIO, e.getEstado()));
    }

    @Test
    void testActualizarTarifa() {
        parqueadero.actualizarTarifa(TipoVehiculo.CARRO, 5000, 15);
        assertEquals(5000, parqueadero.getTarifaPorTipo(TipoVehiculo.CARRO).getValorPorHora());
        assertEquals(15, parqueadero.getTarifaPorTipo(TipoVehiculo.CARRO).getDescuento());
    }

    @Test
    void testAgregarUsuario() {
        int cantidadAntes = parqueadero.getUsuarios().size();
        parqueadero.agregarUsuario("Nuevo Usuario", "nuevo1", co.edu.uniquindio.parkuq.enums.TipoUsuario.ESTUDIANTE,
                co.edu.uniquindio.parkuq.enums.Rol.OPERADOR, "pass123");
        assertEquals(cantidadAntes + 1, parqueadero.getUsuarios().size());
    }

    @Test
    void testGenerarReporte() throws Exception {
        parqueadero.registrarIngreso("REP001", TipoVehiculo.CARRO, "Test", "000");
        String reporte = parqueadero.generarReporte();
        assertNotNull(reporte);
        assertFalse(reporte.isEmpty());
        assertTrue(reporte.contains("PARKUQ"));
    }

    @Test
    void testHistorialVehiculosSeActualiza() throws Exception {
        parqueadero.registrarIngreso("HIST01", TipoVehiculo.MOTOCICLETA, "Hist", "999");
        parqueadero.registrarSalida("HIST01");
        assertEquals(1, parqueadero.getHistorialVehiculos().size());
        assertEquals(0, parqueadero.getVehiculosActivos().size());
    }
}
