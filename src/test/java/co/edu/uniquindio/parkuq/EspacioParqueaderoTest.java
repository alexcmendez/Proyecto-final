package co.edu.uniquindio.parkuq;

import co.edu.uniquindio.parkuq.enums.EstadoEspacio;
import co.edu.uniquindio.parkuq.enums.TipoEspacio;
import co.edu.uniquindio.parkuq.model.Carro;
import co.edu.uniquindio.parkuq.model.EspacioParqueadero;
import co.edu.uniquindio.parkuq.model.Vehiculo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EspacioParqueaderoTest {

    @Test
    void testCrearEspacio() {
        EspacioParqueadero espacio = new EspacioParqueadero("C-001", TipoEspacio.CARRO, EstadoEspacio.DISPONIBLE);
        assertEquals("C-001", espacio.getCodigo());
        assertEquals(TipoEspacio.CARRO, espacio.getTipoEspacio());
        assertEquals(EstadoEspacio.DISPONIBLE, espacio.getEstado());
        assertNull(espacio.getVehiculoAsignado());
    }

    @Test
    void testCambiarEstadoAOcupado() {
        EspacioParqueadero espacio = new EspacioParqueadero("M-001", TipoEspacio.MOTOCICLETA, EstadoEspacio.DISPONIBLE);
        espacio.setEstado(EstadoEspacio.OCUPADO);
        assertEquals(EstadoEspacio.OCUPADO, espacio.getEstado());
    }

    @Test
    void testCambiarEstadoFueraDeServicio() {
        EspacioParqueadero espacio = new EspacioParqueadero("B-001", TipoEspacio.BICICLETA, EstadoEspacio.DISPONIBLE);
        espacio.setEstado(EstadoEspacio.FUERA_DE_SERVICIO);
        assertEquals(EstadoEspacio.FUERA_DE_SERVICIO, espacio.getEstado());
    }

    @Test
    void testAsignarVehiculo() {
        EspacioParqueadero espacio = new EspacioParqueadero("C-002", TipoEspacio.CARRO, EstadoEspacio.DISPONIBLE);
        Vehiculo carro = new Carro("ZZZ999", "Ana", "123");
        espacio.setVehiculoAsignado(carro);
        espacio.setEstado(EstadoEspacio.OCUPADO);

        assertNotNull(espacio.getVehiculoAsignado());
        assertEquals("ZZZ999", espacio.getVehiculoAsignado().getPlaca());
        assertEquals("ZZZ999", espacio.getPlacaVehiculo());
        assertEquals(EstadoEspacio.OCUPADO, espacio.getEstado());
    }

    @Test
    void testLiberarEspacio() {
        EspacioParqueadero espacio = new EspacioParqueadero("C-003", TipoEspacio.CARRO, EstadoEspacio.OCUPADO);
        espacio.setVehiculoAsignado(null);
        espacio.setEstado(EstadoEspacio.DISPONIBLE);

        assertNull(espacio.getVehiculoAsignado());
        assertEquals(EstadoEspacio.DISPONIBLE, espacio.getEstado());
    }

    @Test
    void testPlacaVehiculoSinAsignacion() {
        EspacioParqueadero espacio = new EspacioParqueadero("C-004", TipoEspacio.CARRO, EstadoEspacio.DISPONIBLE);
        assertEquals("-", espacio.getPlacaVehiculo());
    }

    @Test
    void testToString() {
        EspacioParqueadero espacio = new EspacioParqueadero("C-005", TipoEspacio.CARRO, EstadoEspacio.DISPONIBLE);
        String resultado = espacio.toString();
        assertTrue(resultado.contains("C-005"));
        assertTrue(resultado.contains("CARRO"));
        assertTrue(resultado.contains("DISPONIBLE"));
    }
}
