package modelo;

import java.time.LocalDateTime;

public class Registro {

    public String identificador;
    public TipoVehiculo tipoVehiculo;
    public Cliente cliente;
    public LocalDateTime horaEntrada;
    public LocalDateTime horaSalida;
    public double valor;
    public String medioPago;
    public boolean activo;
}
