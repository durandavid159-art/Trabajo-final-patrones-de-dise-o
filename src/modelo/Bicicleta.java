package modelo;

public class Bicicleta extends Vehiculo {

    public static final TipoVehiculo TIPO = new TipoBicicleta();

    private String codigoFicha;

    public Bicicleta(String codigoFicha) {
        super(TIPO);
        this.codigoFicha = codigoFicha;
    }

    public String getIdentificador() {
        return codigoFicha;
    }

    public String getCodigoFicha() {
        return codigoFicha;
    }
}
