package modelo;

public abstract class VehiculoConPlaca extends Vehiculo{
    
    private final String placa;

    public VehiculoConPlaca(String placa, TipoVehiculo tipoVehiculo) {
        super(tipoVehiculo);
        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }

    @Override
    public String getIdentificador() {
        return placa;
    }
}
