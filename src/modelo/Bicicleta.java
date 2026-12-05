package modelo;

public class Bicicleta extends Vehiculo {

    public static final TipoVehiculo TIPO = new TipoBicicleta();

    private String codigoFicha;

    public Bicicleta(String codigoFicha) {
        super(null, TIPO);
        this.codigoFicha = codigoFicha;
    }

    @Override
    public String getPlaca() {
        throw new UnsupportedOperationException("Las bicicletas no tienen placa");
    }

    public String getCodigoFicha() {
        return codigoFicha;
    }
}
