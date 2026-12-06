package modelo;

public class Carro extends VehiculoConPlaca {

    public static final TipoVehiculo TIPO = new TipoCarro();

    public Carro(String placa) {
        super(placa, TIPO);
    }
}
