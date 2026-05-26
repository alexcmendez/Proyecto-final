package co.edu.uniquindio.parkuq.model;

import co.edu.uniquindio.parkuq.enums.TipoVehiculo;

public class Carro extends Vehiculo {

    public Carro(String placa, String nombreConductor, String identificacionConductor) {
        super(placa, TipoVehiculo.CARRO, nombreConductor, identificacionConductor);
    }
}
