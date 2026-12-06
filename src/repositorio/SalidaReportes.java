package repositorio;

import java.util.Map;

public interface SalidaReportes {
    
    void imprimirCierre(Map<String, Double> totales);

    void imprimirReporte(Map<String, Integer> conteo, double ingresos);
}
