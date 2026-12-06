package impresion;

import modelo.ClienteMensualidad;
import modelo.Registro;

public class ImpresoraTiquetes {
    
    public void imprimirEntrada(Registro registro) {
        imprimirEncabezado("      TIQUETE DE ENTRADA");
        System.out.println("Vehiculo: " + registro.tipoVehiculo.getNombre() + " " + registro.identificador);
        System.out.println("Cliente:  " + registro.cliente.getNombre());
        System.out.println("Entrada:  " + registro.horaEntrada.toLocalTime());
        System.out.println("==============================");
        System.out.println();
    }

    public void imprimirSalida(Registro registro, long horas, String referencia) {
        imprimirEncabezado("      TIQUETE DE SALIDA");
        System.out.println("Vehiculo: " + registro.tipoVehiculo.getNombre() + " " + registro.identificador);
        System.out.println("Cliente:  " + registro.cliente.getNombre());
        System.out.println("Entrada:  " + registro.horaEntrada.toLocalTime());
        System.out.println("Salida:   " + registro.horaSalida.toLocalTime());
        System.out.println("Tiempo:   " + horas + " h");
        if (registro.cliente instanceof ClienteMensualidad) {
            System.out.println("Valor:    Mensualidad");
        } else {
            System.out.println("Valor:    " + FormatoDinero.formatear(registro.valor));
        }
        System.out.println("Pago:     " + registro.medioPago);
        if (!referencia.equals("")) {
            System.out.println("Ref.:     " + referencia);
        }
        System.out.println("==============================");
    }

    private void imprimirEncabezado(String titulo) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println(titulo);
        System.out.println("==============================");
    }
}
