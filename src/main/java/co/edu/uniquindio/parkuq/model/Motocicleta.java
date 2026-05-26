package co.edu.uniquindio.parkuq.model;

import co.edu.uniquindio.parkuq.enums.TipoVehiculo;

public class Motocicleta extends Vehiculo {

    public Motocicleta(String placa, String nombreConductor, String identificacionConductor) {
        super(placa, TipoVehiculo.MOTOCICLETA, nombreConductor, identificacionConductor);
    }
}
