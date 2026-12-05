package impresion;

public class ImpresoraReportes {
    public void imprimirCierre(double efectivo, double tarjeta, double nequi) {
        double total = efectivo + tarjeta + nequi;
        System.out.println("======= CIERRE DE CAJA =======");
        System.out.println("Efectivo: " + FormatoDinero.formatear(efectivo));
        System.out.println("Tarjeta:  " + FormatoDinero.formatear(tarjeta));
        System.out.println("Nequi:    " + FormatoDinero.formatear(nequi));
        System.out.println("Total:    " + FormatoDinero.formatear(total));
        System.out.println("==============================");
        System.out.println();
    }
}
