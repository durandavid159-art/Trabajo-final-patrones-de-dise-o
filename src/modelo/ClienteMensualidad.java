package modelo;

public class ClienteMensualidad extends Cliente {

    public ClienteMensualidad(String nombre, String correo) {
        super(nombre, correo, false);
    }

    @Override
    public double calcularCobro(double valorBase) {
        return 0;
    }

    @Override
    public String describirValor(String valorFormateado) {
        return "Mensualidad";
    }
}
