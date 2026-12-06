package pago;

public class PagoEfectivo implements  MedioPago{
    
    @Override
    public String getNombre() {
        return "EFECTIVO";
    }

    @Override
    public String getEtiquetaCierre() {
        return "Efectivo";
    }

    @Override
    public double calcularValorFinal(double valor) {
        return valor;
    }

    @Override
    public String generarReferencia() {
        return "";
    }
}
