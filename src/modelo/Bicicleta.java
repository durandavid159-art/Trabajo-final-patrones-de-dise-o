package modelo;

public class Bicicleta extends Vehiculo {

    private final String codigoFicha;

    public Bicicleta(String codigoFicha, TipoVehiculo tipo) {
        super(tipo);
        this.codigoFicha = codigoFicha;
    }

    @Override
    public String getIdentificador() {
        return codigoFicha;
    }

    public String getCodigoFicha() {
        return codigoFicha;
    }
}
