package service

import model.Transaccion

class TransaccionService {

  def esTransaccionSegura(monto: Double): Boolean = {
    monto > 0 && monto <= 10000
  }

  def calcularComision(banco: String, tasa: Double)(monto: Double): Double = {
    tasa * monto
  }

  def procesarLote(transacciones: List[Transaccion], filtro: Transaccion => Boolean, transformacion: Transaccion => Double): List[Double] = {
    transacciones.filter(filtro).map(transformacion)
  }

  def mesajeria(tipo: String): String = {
    tipo match{
      case "DEPOSITO" => "El Banco es de tipo deposito"
      case "RETIRO" => "El Banco es de tipo retiro"
      case "TRANSFERENCIA" => "El Banco es de tipo transferencia"
      case _ => "El Banco es desconocido"
    }
  }

}
