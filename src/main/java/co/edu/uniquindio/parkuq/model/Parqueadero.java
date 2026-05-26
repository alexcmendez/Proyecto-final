package co.edu.uniquindio.parkuq.model;

import co.edu.uniquindio.parkuq.enums.*;
import co.edu.uniquindio.parkuq.exceptions.NoHayEspaciosException;
import co.edu.uniquindio.parkuq.exceptions.PlacaDuplicadaException;
import co.edu.uniquindio.parkuq.exceptions.VehiculoNoEncontradoException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Parqueadero {

    private ArrayList<Vehiculo> vehiculosActivos;
    private ArrayList<Vehiculo> historialVehiculos;
    private ArrayList<EspacioParqueadero> espacios;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Tarifa> tarifas;

    public Parqueadero() {
        vehiculosActivos = new ArrayList<>();
        historialVehiculos = new ArrayList<>();
        espacios = new ArrayList<>();
        usuarios = new ArrayList<>();
        tarifas = new ArrayList<>();

        inicializarDatos();
    }

    private void inicializarDatos() {
        espacios.add(new EspacioParqueadero("C-001", TipoEspacio.CARRO, EstadoEspacio.DISPONIBLE));
        espacios.add(new EspacioParqueadero("C-002", TipoEspacio.CARRO, EstadoEspacio.DISPONIBLE));
        espacios.add(new EspacioParqueadero("C-003", TipoEspacio.CARRO, EstadoEspacio.DISPONIBLE));
        espacios.add(new EspacioParqueadero("C-004", TipoEspacio.CARRO, EstadoEspacio.DISPONIBLE));
        espacios.add(new EspacioParqueadero("C-005", TipoEspacio.CARRO, EstadoEspacio.DISPONIBLE));

        espacios.add(new EspacioParqueadero("M-001", TipoEspacio.MOTOCICLETA, EstadoEspacio.DISPONIBLE));
        espacios.add(new EspacioParqueadero("M-002", TipoEspacio.MOTOCICLETA, EstadoEspacio.DISPONIBLE));
        espacios.add(new EspacioParqueadero("M-003", TipoEspacio.MOTOCICLETA, EstadoEspacio.DISPONIBLE));

        espacios.add(new EspacioParqueadero("B-001", TipoEspacio.BICICLETA, EstadoEspacio.DISPONIBLE));
        espacios.add(new EspacioParqueadero("B-002", TipoEspacio.BICICLETA, EstadoEspacio.DISPONIBLE));

        tarifas.add(new Tarifa(TipoVehiculo.CARRO, 3000, 0));
        tarifas.add(new Tarifa(TipoVehiculo.MOTOCICLETA, 2000, 0));
        tarifas.add(new Tarifa(TipoVehiculo.BICICLETA, 1000, 0));

        usuarios.add(new Usuario("Administrador", "admin", TipoUsuario.ADMINISTRATIVO, Rol.ADMINISTRADOR, "admin123"));
        usuarios.add(new Usuario("Operador Principal", "op1", TipoUsuario.ADMINISTRATIVO, Rol.OPERADOR, "op123"));
    }

    public Vehiculo registrarIngreso(String placa, TipoVehiculo tipo, String nombreConductor, String identificacion)
            throws PlacaDuplicadaException, NoHayEspaciosException {

        for (Vehiculo v : vehiculosActivos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                throw new PlacaDuplicadaException("Ya hay un vehículo con placa " + placa + " en el parqueadero.");
            }
        }

        TipoEspacio tipoEspacio = TipoEspacio.valueOf(tipo.name());
        EspacioParqueadero espacioLibre = null;

        for (EspacioParqueadero espacio : espacios) {
            if (espacio.getEstado() == EstadoEspacio.DISPONIBLE && espacio.getTipoEspacio() == tipoEspacio) {
                espacioLibre = espacio;
                break;
            }
        }

        if (espacioLibre == null) {
            throw new NoHayEspaciosException("No hay espacios disponibles para " + tipo + ".");
        }

        Vehiculo vehiculo;

        if (tipo == TipoVehiculo.CARRO) {
            vehiculo = new Carro(placa.toUpperCase(), nombreConductor, identificacion);
        } else if (tipo == TipoVehiculo.MOTOCICLETA) {
            vehiculo = new Motocicleta(placa.toUpperCase(), nombreConductor, identificacion);
        } else {
            vehiculo = new Bicicleta(placa.toUpperCase(), nombreConductor, identificacion);
        }

        vehiculo.setEspacioAsignado(espacioLibre.getCodigo());
        espacioLibre.setEstado(EstadoEspacio.OCUPADO);
        espacioLibre.setVehiculoAsignado(vehiculo);

        vehiculosActivos.add(vehiculo);
        historialVehiculos.add(vehiculo);

        return vehiculo;
    }

    public double registrarSalida(String placa) throws VehiculoNoEncontradoException {
        Vehiculo vehiculo = null;

        for (Vehiculo v : vehiculosActivos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                vehiculo = v;
                break;
            }
        }

        if (vehiculo == null) {
            throw new VehiculoNoEncontradoException(
                    "No se encontró un vehículo con placa " + placa + " en el parqueadero.");
        }

        LocalDateTime ahora = LocalDateTime.now();
        long minutos = ChronoUnit.MINUTES.between(vehiculo.getHoraIngreso(), ahora);
        double horas = Math.ceil(minutos / 60.0);

        if (horas < 1) {
            horas = 1;
        }

        Tarifa tarifa = getTarifaPorTipo(vehiculo.getTipoVehiculo());
        double total = tarifa.calcularValor(horas);

        for (EspacioParqueadero espacio : espacios) {
            if (espacio.getCodigo().equals(vehiculo.getEspacioAsignado())) {
                espacio.setEstado(EstadoEspacio.DISPONIBLE);
                espacio.setVehiculoAsignado(null);
                break;
            }
        }

        vehiculo.setEstado(EstadoVehiculo.SALIO);
        vehiculo.setHoraSalida(ahora);
        vehiculo.setValorPagado(total);
        vehiculosActivos.remove(vehiculo);

        return total;
    }

    public Usuario login(String identificacion, String contrasena) {
        for (Usuario u : usuarios) {
            if (u.getIdentificacion().equals(identificacion) && u.getContrasena().equals(contrasena)) {
                return u;
            }
        }
        return null;
    }

    public void agregarEspacio(String codigo, TipoEspacio tipo) {
        EspacioParqueadero nuevoEspacio = new EspacioParqueadero(codigo, tipo, EstadoEspacio.DISPONIBLE);
        espacios.add(nuevoEspacio);
    }

    public void modificarEstadoEspacio(String codigo, EstadoEspacio nuevoEstado) {
        for (EspacioParqueadero espacio : espacios) {
            if (espacio.getCodigo().equals(codigo)) {
                espacio.setEstado(nuevoEstado);
                break;
            }
        }
    }

    public void actualizarTarifa(TipoVehiculo tipo, double valorPorHora, double descuento) {
        for (Tarifa t : tarifas) {
            if (t.getTipoVehiculo() == tipo) {
                t.setValorPorHora(valorPorHora);
                t.setDescuento(descuento);
                break;
            }
        }
    }

    public void agregarUsuario(String nombre, String identificacion, TipoUsuario tipoUsuario, Rol rol, String contrasena) {
        Usuario nuevoUsuario = new Usuario(nombre, identificacion, tipoUsuario, rol, contrasena);
        usuarios.add(nuevoUsuario);
    }

    public String generarReporte() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDate hoy = LocalDate.now();

        int totalVehiculosHoy = 0;
        double ingresosHoy = 0;
        long totalMinutos = 0;
        int vehiculosSalidos = 0;
        int vehiculosMasDe2Horas = 0;

        for (Vehiculo v : historialVehiculos) {
            if (v.getHoraIngreso().toLocalDate().equals(hoy)) {
                totalVehiculosHoy++;
                if (v.getEstado() == EstadoVehiculo.SALIO && v.getHoraSalida() != null) {
                    ingresosHoy += v.getValorPagado();
                    totalMinutos += ChronoUnit.MINUTES.between(v.getHoraIngreso(), v.getHoraSalida());
                    vehiculosSalidos++;
                }
            }
        }

        for (Vehiculo v : vehiculosActivos) {
            long horasEnParqueadero = ChronoUnit.HOURS.between(v.getHoraIngreso(), LocalDateTime.now());
            if (horasEnParqueadero >= 2) {
                vehiculosMasDe2Horas++;
            }
        }

        double tiempoPromedio = 0;
        if (vehiculosSalidos > 0) {
            tiempoPromedio = (double) totalMinutos / vehiculosSalidos;
        }

        StringBuilder reporte = new StringBuilder();
        reporte.append("========================================\n");
        reporte.append("   REPORTE DE PARQUEADERO - PARKUQ\n");
        reporte.append("   Fecha: ").append(hoy.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))).append("\n");
        reporte.append("========================================\n\n");
        reporte.append("Total vehículos ingresados hoy: ").append(totalVehiculosHoy).append("\n");
        reporte.append("Vehículos actualmente en el parqueadero: ").append(vehiculosActivos.size()).append("\n");
        reporte.append(String.format("Ingresos generados hoy: $%.0f%n", ingresosHoy));
        reporte.append(String.format("Tiempo promedio de permanencia: %.0f minutos%n", tiempoPromedio));
        reporte.append("Vehículos con más de 2 horas: ").append(vehiculosMasDe2Horas).append("\n");
        reporte.append("\n----------------------------------------\n");
        reporte.append("VEHÍCULOS ACTUALMENTE EN EL PARQUEADERO:\n");
        reporte.append("----------------------------------------\n");

        if (vehiculosActivos.isEmpty()) {
            reporte.append("No hay vehículos en este momento.\n");
        } else {
            for (Vehiculo v : vehiculosActivos) {
                long minutosEnParqueadero = ChronoUnit.MINUTES.between(v.getHoraIngreso(), LocalDateTime.now());
                reporte.append(String.format("%-12s | %-12s | Espacio: %-6s | Ingreso: %s | %d min%n",
                        v.getPlaca(),
                        v.getTipoVehiculo(),
                        v.getEspacioAsignado(),
                        v.getHoraIngreso().format(formato),
                        minutosEnParqueadero));
            }
        }

        reporte.append("========================================\n");
        return reporte.toString();
    }

    public Tarifa getTarifaPorTipo(TipoVehiculo tipo) {
        for (Tarifa t : tarifas) {
            if (t.getTipoVehiculo() == tipo) {
                return t;
            }
        }
        return new Tarifa(tipo, 3000, 0);
    }

    public ArrayList<Vehiculo> getVehiculosActivos() {
        return vehiculosActivos;
    }

    public ArrayList<Vehiculo> getHistorialVehiculos() {
        return historialVehiculos;
    }

    public ArrayList<EspacioParqueadero> getEspacios() {
        return espacios;
    }

    public ArrayList<EspacioParqueadero> getEspaciosDisponibles() {
        ArrayList<EspacioParqueadero> disponibles = new ArrayList<>();
        for (EspacioParqueadero e : espacios) {
            if (e.getEstado() == EstadoEspacio.DISPONIBLE) {
                disponibles.add(e);
            }
        }
        return disponibles;
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public ArrayList<Tarifa> getTarifas() {
        return tarifas;
    }
}
