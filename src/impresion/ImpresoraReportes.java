package impresion;

import java.util.Map;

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

    public void imprimirReporte(Map<String, Integer> conteo, double ingresos) {
        System.out.println("====== REPORTE MENSUAL =======");
        for (Map.Entry<String, Integer> linea : conteo.entrySet()) {
            System.out.printf("%-12s%d%n", linea.getKey() + ":", linea.getValue());
        }
        System.out.println("Ingresos:   " + FormatoDinero.formatear(ingresos));
        System.out.println("==============================");
        System.out.println();
    }
}
