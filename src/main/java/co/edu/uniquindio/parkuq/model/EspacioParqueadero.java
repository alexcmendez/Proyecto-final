package co.edu.uniquindio.parkuq.model;

import co.edu.uniquindio.parkuq.enums.EstadoEspacio;
import co.edu.uniquindio.parkuq.enums.TipoEspacio;

public class EspacioParqueadero {

    private String codigo;
    private TipoEspacio tipoEspacio;
    private EstadoEspacio estado;
    private Vehiculo vehiculoAsignado;

    public EspacioParqueadero(String codigo, TipoEspacio tipoEspacio, EstadoEspacio estado) {
        this.codigo = codigo;
        this.tipoEspacio = tipoEspacio;
        this.estado = estado;
        this.vehiculoAsignado = null;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public TipoEspacio getTipoEspacio() {
        return tipoEspacio;
    }

    public void setTipoEspacio(TipoEspacio tipoEspacio) {
        this.tipoEspacio = tipoEspacio;
    }

    public EstadoEspacio getEstado() {
        return estado;
    }

    public void setEstado(EstadoEspacio estado) {
        this.estado = estado;
    }

    public Vehiculo getVehiculoAsignado() {
        return vehiculoAsignado;
    }

    public void setVehiculoAsignado(Vehiculo vehiculoAsignado) {
        this.vehiculoAsignado = vehiculoAsignado;
    }

    public String getPlacaVehiculo() {
        if (vehiculoAsignado != null) {
            return vehiculoAsignado.getPlaca();
        }
        return "-";
    }

    @Override
    public String toString() {
        return codigo + " - " + tipoEspacio + " - " + estado;
    }
}
