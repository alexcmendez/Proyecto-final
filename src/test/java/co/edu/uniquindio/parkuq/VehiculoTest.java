package co.edu.uniquindio.parkuq;

import co.edu.uniquindio.parkuq.enums.EstadoVehiculo;
import co.edu.uniquindio.parkuq.enums.TipoVehiculo;
import co.edu.uniquindio.parkuq.model.Bicicleta;
import co.edu.uniquindio.parkuq.model.Carro;
import co.edu.uniquindio.parkuq.model.Motocicleta;
import co.edu.uniquindio.parkuq.model.Vehiculo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoTest {

    @Test
    void testCrearCarro() {
        Carro carro = new Carro("ABC123", "Juan Pérez", "1234567890");
        assertEquals("ABC123", carro.getPlaca());
        assertEquals(TipoVehiculo.CARRO, carro.getTipoVehiculo());
        assertEquals("Juan Pérez", carro.getNombreConductor());
        assertEquals("1234567890", carro.getIdentificacionConductor());
        assertEquals(EstadoVehiculo.DENTRO, carro.getEstado());
        assertNotNull(carro.getHoraIngreso());
        assertNull(carro.getHoraSalida());
    }

    @Test
    void testCrearMotocicleta() {
        Motocicleta moto = new Motocicleta("XYZ789", "María López", "9876543210");
        assertEquals("XYZ789", moto.getPlaca());
        assertEquals(TipoVehiculo.MOTOCICLETA, moto.getTipoVehiculo());
        assertEquals("María López", moto.getNombreConductor());
        assertEquals(EstadoVehiculo.DENTRO, moto.getEstado());
    }

    @Test
    void testCrearBicicleta() {
        Bicicleta bici = new Bicicleta("B001", "Carlos Ruiz", "1122334455");
        assertEquals("B001", bici.getPlaca());
        assertEquals(TipoVehiculo.BICICLETA, bici.getTipoVehiculo());
        assertEquals("Carlos Ruiz", bici.getNombreConductor());
        assertEquals(EstadoVehiculo.DENTRO, bici.getEstado());
    }

    @Test
    void testSetterPlaca() {
        Carro carro = new Carro("ABC123", "Juan", "111");
        carro.setPlaca("DEF456");
        assertEquals("DEF456", carro.getPlaca());
    }

    @Test
    void testSetterEspacio() {
        Vehiculo vehiculo = new Carro("ABC123", "Juan", "111");
        assertNull(vehiculo.getEspacioAsignado());
        vehiculo.setEspacioAsignado("C-001");
        assertEquals("C-001", vehiculo.getEspacioAsignado());
    }

    @Test
    void testCambiarEstado() {
        Vehiculo vehiculo = new Carro("LMN321", "Pedro", "555");
        assertEquals(EstadoVehiculo.DENTRO, vehiculo.getEstado());
        vehiculo.setEstado(EstadoVehiculo.SALIO);
        assertEquals(EstadoVehiculo.SALIO, vehiculo.getEstado());
    }

    @Test
    void testValorPagadoInicial() {
        Vehiculo vehiculo = new Carro("OPQ654", "Luis", "999");
        assertEquals(0.0, vehiculo.getValorPagado());
    }

    @Test
    void testToString() {
        Carro carro = new Carro("RST987", "Ana Gómez", "444");
        String resultado = carro.toString();
        assertTrue(resultado.contains("RST987"));
        assertTrue(resultado.contains("CARRO"));
    }
}
