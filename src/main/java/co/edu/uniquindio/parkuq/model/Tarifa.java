package co.edu.uniquindio.parkuq.model;

import co.edu.uniquindio.parkuq.enums.TipoVehiculo;

public class Tarifa {

    private TipoVehiculo tipoVehiculo;
    private double valorPorHora;
    private double descuento;

    public Tarifa(TipoVehiculo tipoVehiculo, double valorPorHora, double descuento) {
        this.tipoVehiculo = tipoVehiculo;
        this.valorPorHora = valorPorHora;
        this.descuento = descuento;
    }

    public double calcularValor(double horas) {
        double total = horas * valorPorHora;
        double valorConDescuento = total * (1 - descuento / 100.0);
        return valorConDescuento;
    }

    public TipoVehiculo getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public double getValorPorHora() {
        return valorPorHora;
    }

    public void setValorPorHora(double valorPorHora) {
        this.valorPorHora = valorPorHora;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    @Override
    public String toString() {
        return tipoVehiculo + " - $" + valorPorHora + "/hora - " + descuento + "% descuento";
    }
}
