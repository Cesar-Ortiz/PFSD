import model.Transaccion
import service.TransaccionService

object Main {
  def main(args: Array[String]): Unit = {

    val transacciones = List(
      Transaccion(1, 101, 500.0, "DEPOSITO"),
      Transaccion(2, 102, 1200.0, "RETIRO"),
      Transaccion(3, 103, 300.0, "TRANSFERENCIA")
    )

    val servicio = new TransaccionService()

    val comisionGenerica = servicio.calcularComision("generico", 0.02)
    val comisionVIP = servicio.calcularComision("VIP",0.005)

    val transaccionesSeguras = transacciones.filter(t => servicio.esTransaccionSegura(t.monto))

    val comisionesTransaccion = transaccionesSeguras.map(t => comisionGenerica(t.monto))

    val transaccionesFiltradas = servicio.procesarLote(transaccionesSeguras, t => t.tipo == "DEPOSITO", t => t.monto + 500.00)

    println(transaccionesSeguras)
    println(comisionesTransaccion)
    println(transaccionesFiltradas)
    println(transaccionesSeguras.map(t => servicio.mesajeria(t.tipo)))
  }
}
