package modelo;

public class Moto extends VehiculoConPlaca {

    public static final TipoVehiculo TIPO = new TipoMoto();

    public Moto(String placa) {
        super(placa, TIPO);
    }
}
