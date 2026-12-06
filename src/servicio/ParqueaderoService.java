package servicio;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import impresion.ImpresoraReportes;
import impresion.ImpresoraTiquetes;
import modelo.Bicicleta;
import modelo.Cliente;
import modelo.ClienteMensualidad;
import modelo.Registro;
import modelo.TipoVehiculo;
import modelo.Vehiculo;
import notificacion.NotificadorCorreo;
import pago.MedioPago;
import repositorio.RepositorioMemoria;

public class ParqueaderoService {

    private RepositorioMemoria repositorio = new RepositorioMemoria();
    private NotificadorCorreo notificador = new NotificadorCorreo();
    private ImpresoraTiquetes impresora;
    private ImpresoraReportes impresoraReportes;
    private List<TipoVehiculo> tiposVehiculo;


    private List<MedioPago> mediosPago;
    private Map<String, Double> totales = new LinkedHashMap<>();

    public ParqueaderoService(ImpresoraTiquetes impresora, ImpresoraReportes impresoraReportes, List<TipoVehiculo> tiposVehiculo, List<MedioPago> mediosPago) {
        this.impresora = impresora;
        this.impresoraReportes = impresoraReportes;
        this.tiposVehiculo = tiposVehiculo;
        this.mediosPago = mediosPago;
    }

    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {

        String identificador;

        if (vehiculo instanceof Bicicleta) {
            identificador = ((Bicicleta) vehiculo).getCodigoFicha();
        } else {
            identificador = vehiculo.getPlaca();
        }

        TipoVehiculo tipo = vehiculo.getTipoVehiculo();
        if (repositorio.contarActivosPorTipo(tipo.getNombre()) >= tipo.getCupos()) {
            System.out.println("No hay cupo para " + tipo.getNombre() + " (" + identificador + ")");
            System.out.println();
            return;
        }

        Registro registro = new Registro();
        registro.identificador = identificador;
        registro.tipoVehiculo = tipo;
        registro.cliente = cliente;
        registro.horaEntrada = hora;
        registro.activo = true;
        repositorio.guardar(registro);
        impresora.imprimirEntrada(registro);
    }

    public void registrarSalida(String identificador, LocalDateTime hora, String medioPago) {

        Registro registro = repositorio.buscarActivo(identificador);

        if (registro == null) {
            System.out.println("No se encontro el vehiculo " + identificador);
            System.out.println();
            return;
        }

        long minutos = Duration.between(registro.horaEntrada, hora).toMinutes();
        long horas = minutos / 60;
        if (minutos % 60 != 0) {
            horas = horas + 1;
        }

        double valor = registro.tipoVehiculo.calcularTarifa(horas);
        if (registro.cliente.isEstudiante()) {
            valor = valor - (valor * 0.10);
        }
        if (registro.cliente instanceof ClienteMensualidad) {
            valor = 0;
        }

        MedioPago medio = buscarMedioPago(medioPago);
        if (medio == null) {
            System.out.println("Medio de pago no valido: " + medioPago);
            System.out.println();
            return;
        }
        valor = medio.calcularValorFinal(valor);
        totales.merge(medio.getNombre(), valor, Double::sum);
        String referencia = medio.generarReferencia();

        if (!(registro.cliente instanceof ClienteMensualidad)) {
            registro.cliente.pagar(valor);
        }

        registro.horaSalida = hora;
        registro.valor = valor;
        registro.medioPago = medioPago;
        registro.activo = false;
        impresora.imprimirSalida(registro, horas, referencia);

        if (registro.cliente.getCorreo() != null) {
            notificador.enviar(registro.cliente.getCorreo(), "Salida registrada",
                    "Su vehiculo " + registro.identificador + " salio a las " + hora.toLocalTime() + ".");
        }
        System.out.println();
    }

    private MedioPago buscarMedioPago(String nombre) {
        for (MedioPago medio : mediosPago) {
            if (medio.getNombre().equals(nombre)) {
                return medio;
            }
        }
        return null;
    }

    public void cerrarCaja() {

        Map<String, Double> cierre = new LinkedHashMap<>();

        for (MedioPago medio : mediosPago) {
            cierre.put(medio.getEtiquetaCierre(), totales.getOrDefault(medio.getNombre(), 0.0));
        }

        impresoraReportes.imprimirCierre(cierre);

        totales.clear();
    }

    public void generarReporteMensual() {
        Map<String, Integer> conteo = new LinkedHashMap<>();
        for (TipoVehiculo tipo : tiposVehiculo) {
            conteo.put(tipo.getEtiquetaReporte(), repositorio.contarPorTipo(tipo.getNombre()));
        }
        double ingresos = 0;
        for (Registro r : repositorio.listar()) {
            if (!r.activo) {
                ingresos = ingresos + r.valor;
            }
        }
        impresoraReportes.imprimirReporte(conteo, ingresos);
    }

    public void enviarCorreoPromocional(String mensaje) {
        for (Registro r : repositorio.listar()) {
            if (r.cliente.getCorreo() != null) {
                notificador.enviar(r.cliente.getCorreo(), "Promocion", mensaje);
            }
        }
        System.out.println();
    }
}
