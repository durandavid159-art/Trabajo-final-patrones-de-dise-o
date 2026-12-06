package pago;

public interface MedioPago {

    String getNombre();

    String getEtiquetaCierre();

    double calcularValorFinal(double valor);

    String generarReferencia();
}
