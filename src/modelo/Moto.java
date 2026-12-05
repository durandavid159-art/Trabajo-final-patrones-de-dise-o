package modelo;

public class Moto extends Vehiculo {

    public static final TipoVehiculo TIPO = new TipoMoto();

    public Moto(String placa) {
        super(placa, TIPO);
    }
}
