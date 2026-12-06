package impresion;

import java.util.Map;

import repositorio.SalidaReportes;

public class ImpresoraReportes implements SalidaReportes{

    public void imprimirCierre(Map<String, Double> totales) {
        double total = 0;
        System.out.println("======= CIERRE DE CAJA =======");
        for (Map.Entry<String, Double> linea : totales.entrySet()) {
            System.out.printf("%-9s %s%n", linea.getKey() + ":", FormatoDinero.formatear(linea.getValue()));
            total = total + linea.getValue();
        }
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
