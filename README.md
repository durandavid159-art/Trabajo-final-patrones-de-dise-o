## Parte 1. Análisis

| Principio | Clase y método | Problema identificado | Cambio futuro que se vuelve difícil |
|---|---|---|---|
| SRP (responsabilidad única) | `ParqueaderoService.registrarSalida` | Calcula el valor, registra el pago, actualiza el registro, imprime el tiquete y envía el correo | Cambiar el diseño del tiquete obliga a modificar la misma clase que calcula los cobros |
| OCP (abierto/cerrado) | `ParqueaderoService.registrarEntrada`, `registrarSalida`, `cerrarCaja` y `generarReporteMensual` | Usa `switch` y `if` según el tipo de vehículo y el medio de pago | Agregar la camioneta o Daviplata obliga a modificar métodos que ya funcionan |
| LSP (sustitución de Liskov) | `Bicicleta.getPlaca` y `ClienteMensualidad.pagar` | Las subclases lanzan `UnsupportedOperationException` en métodos que la superclase promete | Cualquier código nuevo que reciba un `Vehiculo` o un `Cliente` puede fallar |
| ISP (segregación de interfaces) | `OperacionesParqueadero`, implementada por `Taquillero` y `Administrador` | La interfaz obliga a implementar métodos que no se usan: unos lanzan excepción y otros quedan vacíos | Agregar una operación obliga a modificar todos los roles |
| DIP (inversión de dependencias) | `ParqueaderoService` (atributos `repositorio` y `notificador`) | Crea con `new` las clases concretas de las que depende | Cambiar a notificación por otro medio o a otra forma de guardar obliga a modificar el servicio |

## Parte 2. Refactorización.
 
### SRP, paso 1: impresión de tiquetes
 
- `impresion/FormatoDinero`: reúne el formato de dinero, que estaba repetido.
- `impresion/ImpresoraTiquetes`: imprime los tiquetes de entrada y de salida.
- `ParqueaderoService` recibe la impresora por el constructor y `Main` la crea.
 
### SRP, paso 2: cierre de caja y reporte
 
- `impresion/ImpresoraReportes`: imprime el cierre de caja y el reporte mensual.

### OCP, paso 1: tipos de vehículo
 
- `modelo/TipoVehiculo`: interfaz con nombre, etiqueta del reporte, cupos y cálculo de la tarifa.
- `TipoCarro`, `TipoMoto` y `TipoBicicleta` la implementan; cada una puede cobrar a su manera.
- `Carro`, `Moto` y `Bicicleta` declaran su propio tipo.
- `ParqueaderoService` ya no usa `if` ni `switch` por tipo de vehículo; recibe la lista de tipos desde `Main`.

### OCP, paso 2: medios de pago
 
- `pago/MedioPago`: interfaz con nombre, etiqueta del cierre, valor final y referencia.
- `PagoEfectivo`, `PagoTarjeta` y `PagoNequi` la implementan; cada una aplica su recargo y su referencia.
- `ParqueaderoService` ya no usa `switch` por medio de pago; recibe la lista desde `Main`.

### LSP: vehículos y clientes sustituibles
 
- `Vehiculo` solo promete `getIdentificador()`, que todos pueden cumplir; la placa pasa a `VehiculoConPlaca`.
- `Bicicleta` ya no lanza `UnsupportedOperationException`.
- `ClienteMensualidad` ya no anula `pagar` con una excepción: define que su cobro es cero.
- Se eliminaron las comprobaciones con `instanceof`.

### ISP: interfaces por rol
 
- `OperacionesParqueadero` lo dividi en `OperacionesTaquilla` y `OperacionesAdministracion`.
- `Taquillero` y `Administrador` implementan solo lo que usan; desaparecen las excepciones y los métodos vacíos.

### DIP: depender de interfaces
 
- Creo `RepositorioRegistros`, `Notificador`, `SalidaTiquetes` y `SalidaReportes`.
- `ParqueaderoService` las recibe por el constructor y ya no crea sus dependencias con `new`.
- `Taquillero` y `Administrador` dependen de las interfaces de su rol.
- `Main` es el único lugar donde se arma la aplicación.

## Parte 3. Extensión
 
Solo se crearon clases nuevas, sin condicionales por tipo:
 
- `modelo/TipoCamioneta` y `modelo/Camioneta`: $5.000 por hora o fracción, 1 cupo, línea `Camionetas:` en el reporte.
- `pago/PagoDaviplata`: sin recargo, referencia `DAVIPLATA-` con consecutivo desde 2001, línea `Daviplata:` en el cierre.
- `Main` registra las nuevas clases y agrega la entrada y salida de la camioneta JKL321 de Jorge Perez.
 
Ninguna clase existente (servicio, impresoras, interfaces) se modificó; solo `Main`, donde se arma la aplicación.