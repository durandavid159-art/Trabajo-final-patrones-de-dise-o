package modelo;

public abstract class Vehiculo {

    protected final TipoVehiculo tipoVehiculo;

    public Vehiculo(TipoVehiculo tipoVehiculo) {

        this.tipoVehiculo = tipoVehiculo;
    }

    public abstract String getIdentificador();

    public TipoVehiculo getTipoVehiculo() {
        return tipoVehiculo;
    }
}
