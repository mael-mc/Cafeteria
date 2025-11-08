
package ec.edu.espoch.cafeandino.clases;

import ec.edu.espoch.cafeandino.enumeracion.TipoPago;

public class Factura {
    //atributos
    public int id;
    public  TipoPago tipoPago;
    public double monto;
    public  String RUC;
    public int idPedido;

    public Factura(int id, TipoPago tipoPago) {
        this.id = id;
        this.tipoPago = tipoPago;
        this.monto = 0.0;
        this.RUC =" ";
        this.idPedido = 0;
    }
    public boolean generarFactura(Pedido pedido, Cliente cliente){
         if (pedido != null && cliente != null && cliente.RUC != null && !cliente.RUC.isEmpty()) {
            this.monto = pedido.total;
            this.RUC = cliente.RUC;
            this.idPedido = pedido.identificacion;
            return true;
        }
        return true;
    }
}
