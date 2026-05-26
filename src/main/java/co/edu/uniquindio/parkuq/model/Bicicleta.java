package co.edu.uniquindio.parkuq.model;

import co.edu.uniquindio.parkuq.enums.TipoVehiculo;

public class Bicicleta extends Vehiculo {

    public Bicicleta(String placa, String nombreConductor, String identificacionConductor) {
        super(placa, TipoVehiculo.BICICLETA, nombreConductor, identificacionConductor);
    }
}
