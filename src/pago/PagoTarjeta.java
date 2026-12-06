package pago;

public class PagoTarjeta implements MedioPago{
    
    @Override
    public String getNombre() {
        return "TARJETA";
    }

    @Override
    public String getEtiquetaCierre() {
        return "Tarjeta";
    }

    @Override
    public double calcularValorFinal(double valor) {
        return valor + (valor * 0.03);
    }

    @Override
    public String generarReferencia() {
        return "";
    }
}
