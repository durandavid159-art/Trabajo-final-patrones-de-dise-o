package modelo;

public class Camioneta extends VehiculoConPlaca{
    
    public static final TipoVehiculo TIPO = new TipoCamioneta();

    public Camioneta(String placa) {
        super(placa, TIPO);
    }
}
