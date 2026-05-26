package co.edu.uniquindio.parkuq;

import co.edu.uniquindio.parkuq.enums.TipoVehiculo;
import co.edu.uniquindio.parkuq.model.Tarifa;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TarifaTest {

    @Test
    void testCrearTarifaCarro() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.CARRO, 3000, 0);
        assertEquals(TipoVehiculo.CARRO, tarifa.getTipoVehiculo());
        assertEquals(3000, tarifa.getValorPorHora());
        assertEquals(0, tarifa.getDescuento());
    }

    @Test
    void testCrearTarifaMotocicleta() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.MOTOCICLETA, 2000, 0);
        assertEquals(TipoVehiculo.MOTOCICLETA, tarifa.getTipoVehiculo());
        assertEquals(2000, tarifa.getValorPorHora());
    }

    @Test
    void testCrearTarifaBicicleta() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.BICICLETA, 1000, 0);
        assertEquals(TipoVehiculo.BICICLETA, tarifa.getTipoVehiculo());
        assertEquals(1000, tarifa.getValorPorHora());
    }

    @Test
    void testCalcularValorSinDescuento() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.CARRO, 3000, 0);
        double total = tarifa.calcularValor(2);
        assertEquals(6000, total, 0.01);
    }

    @Test
    void testCalcularValorConDescuento() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.CARRO, 3000, 10);
        double total = tarifa.calcularValor(2);
        assertEquals(5400, total, 0.01);
    }

    @Test
    void testCalcularValorUnaHora() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.MOTOCICLETA, 2000, 0);
        double total = tarifa.calcularValor(1);
        assertEquals(2000, total, 0.01);
    }

    @Test
    void testDescuento50PorCiento() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.BICICLETA, 1000, 50);
        double total = tarifa.calcularValor(3);
        assertEquals(1500, total, 0.01);
    }

    @Test
    void testSetterValorPorHora() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.CARRO, 3000, 0);
        tarifa.setValorPorHora(4000);
        assertEquals(4000, tarifa.getValorPorHora());
    }

    @Test
    void testSetterDescuento() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.CARRO, 3000, 0);
        tarifa.setDescuento(20);
        assertEquals(20, tarifa.getDescuento());
    }

    @Test
    void testToString() {
        Tarifa tarifa = new Tarifa(TipoVehiculo.CARRO, 3000, 10);
        String resultado = tarifa.toString();
        assertTrue(resultado.contains("CARRO"));
        assertTrue(resultado.contains("3000.0"));
    }
}
