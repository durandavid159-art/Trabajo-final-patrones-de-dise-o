package pago;

public class PagoDaviplata implements MedioPago{
    
    private int consecutivo = 2000;

    @Override
    public String getNombre() {
        return "DAVIPLATA";
    }

    @Override
    public String getEtiquetaCierre() {
        return "Daviplata";
    }

    @Override
    public double calcularValorFinal(double valor) {
        return valor;
    }

    @Override
    public String generarReferencia() {
        consecutivo++;
        return "DAVIPLATA-" + consecutivo;
    }
}
