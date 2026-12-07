package app;

import java.time.LocalDateTime;
import java.util.List;

import impresion.ImpresoraReportes;
import impresion.ImpresoraTiquetes;
import modelo.Bicicleta;
import modelo.Camioneta;
import modelo.Carro;
import modelo.Cliente;
import modelo.ClienteMensualidad;
import modelo.Moto;
import modelo.TipoBicicleta;
import modelo.TipoCamioneta;
import modelo.TipoCarro;
import modelo.TipoMoto;
import modelo.TipoVehiculo;
import notificacion.NotificadorCorreo;
import pago.PagoDaviplata;
import pago.PagoEfectivo;
import pago.PagoNequi;
import pago.PagoTarjeta;
import repositorio.RepositorioMemoria;
import roles.Administrador;
import roles.Taquillero;
import servicio.ParqueaderoService;

public class Main {

    public static void main(String[] args) {

        TipoVehiculo tipoCarro = new TipoCarro();
        TipoVehiculo tipoMoto = new TipoMoto();
        TipoVehiculo tipoBicicleta = new TipoBicicleta();
        TipoVehiculo tipoCamioneta = new TipoCamioneta();

        ParqueaderoService servicio = new ParqueaderoService(new RepositorioMemoria(), new NotificadorCorreo(), new ImpresoraTiquetes(), new ImpresoraReportes(),

        List.of(tipoCarro, tipoMoto, tipoBicicleta, tipoCamioneta),
        List.of(new PagoEfectivo(), new PagoTarjeta(), new PagoNequi(), new PagoDaviplata()));
        
        Taquillero taquillero = new Taquillero("Pedro", servicio);
        Administrador administrador = new Administrador("Laura", servicio);

        Cliente ana = new Cliente("Ana Gomez", "ana@correo.com", false);
        Cliente luis = new Cliente("Luis Rios", null, true);
        Cliente marta = new ClienteMensualidad("Marta Lopez", "marta@correo.com");
        Cliente jorge = new Cliente("Jorge Perez", null, false);

        taquillero.registrarEntrada(new Carro("ABC123",tipoCarro), ana, LocalDateTime.of(2026, 11, 27, 8, 0));
        taquillero.registrarEntrada(new Moto("XYZ98F",tipoMoto), luis, LocalDateTime.of(2026, 11, 27, 8, 15));
        taquillero.registrarEntrada(new Bicicleta("B-07", tipoBicicleta), luis, LocalDateTime.of(2026, 11, 27, 8, 30));
        taquillero.registrarEntrada(new Carro("DEF456",tipoCarro), marta, LocalDateTime.of(2026, 11, 27, 9, 0));
        taquillero.registrarEntrada(new Carro("GHI789", tipoCarro), jorge, LocalDateTime.of(2026, 11, 27, 9, 10));

        taquillero.registrarSalida("ABC123", LocalDateTime.of(2026, 11, 27, 10, 20), "EFECTIVO");
        taquillero.registrarSalida("XYZ98F", LocalDateTime.of(2026, 11, 27, 9, 0), "NEQUI");
        taquillero.registrarSalida("B-07", LocalDateTime.of(2026, 11, 27, 12, 0), "TARJETA");
        taquillero.registrarSalida("DEF456", LocalDateTime.of(2026, 11, 27, 17, 0), "EFECTIVO");
        taquillero.registrarSalida("ZZZ000", LocalDateTime.of(2026, 11, 27, 17, 5), "EFECTIVO");

        taquillero.registrarEntrada(new Camioneta("JKL321", tipoCamioneta), jorge, LocalDateTime.of(2026, 11, 27, 13, 0));
        taquillero.registrarSalida("JKL321", LocalDateTime.of(2026, 11, 27, 15, 30), "DAVIPLATA");

        administrador.cerrarCaja();
        administrador.generarReporteMensual();
        administrador.enviarCorreoPromocional("Este fin de semana la primera hora es gratis.");
    }
}
