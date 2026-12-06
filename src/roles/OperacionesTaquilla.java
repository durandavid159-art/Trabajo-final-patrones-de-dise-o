package roles;

import java.time.LocalDateTime;

import modelo.Cliente;
import modelo.Vehiculo;

public interface OperacionesTaquilla {
    
    void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora);

    void registrarSalida(String identificador, LocalDateTime hora, String medioPago);
}
