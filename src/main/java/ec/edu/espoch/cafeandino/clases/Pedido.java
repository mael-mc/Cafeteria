
package ec.edu.espoch.cafeandino.clases;

import ec.edu.espoch.cafeandino.enumeracion.EstadoPedido;

public class Pedido {
    public int identificacion;
    public EstadoPedido estadoPedido;
    public double descuento;
    public  String  montivoCancelacion;
    public double total;
    public String fecha;
    public ItemPedido [] items = new ItemPedido[3];
    //

    public Pedido(EstadoPedido estadoPedido) {
        this.estadoPedido = estadoPedido;
        this.identificacion = identificacion+1;
        items = new ItemPedido[3];
        this.items = new ItemPedido[10] ;
    }
    public boolean  agregarObservacion(String observacion){
          if (observacion != null && !observacion.trim().isEmpty()) {
            this.montivoCancelacion = observacion;
            return true;
        }
        return false;
    }
    public boolean cambiarEstado(EstadoPedido estadoPedido){
        if (estadoPedido != null) {
            this.estadoPedido = estadoPedido;
            return true;
        }
        return true;
    }
    public  boolean cancelarPedido( String motivo){
        this.estadoPedido= EstadoPedido.CANCELADO;
        this.montivoCancelacion =motivo;
        return true;
    }
    public double calcularDescuento(double porcentaje){
        if (porcentaje >= 0 && porcentaje <= 100) {
            this.descuento = porcentaje;
            double subtotal = calcularSubtotal();
            double montoDescuento = subtotal * (porcentaje / 100);
            this.total = subtotal - montoDescuento;
            return montoDescuento;
        }
        return 0;
    }
    public double calcularTotal(){
        double subtotal = calcularSubtotal();
        double descuentoAplicado = subtotal * (descuento / 100);
        this.total = subtotal - descuentoAplicado;
        return this.total;
    }
    private double calcularSubtotal() {
        double subtotal = 0.0;
        for (ItemPedido item : items) {
            if (item != null) {
                // Asumiendo que ItemPedido tiene un atributo 'precio'
                subtotal += item.precio;
            }
        }
        return subtotal;
    }
    public boolean agregarItems(ItemPedido item){
        //
        boolean respuesta =false;
         for (int i = 0; i < items.length; i++) {
            if(item != null){
                items[i] = item;
                respuesta = true;
            }
        }
        return respuesta;
    }
     private boolean estaCancelado() {
        return this.estadoPedido == EstadoPedido.CANCELADO;
    }
    public boolean eliminarItems(ItemPedido item){
        if (item != null && !estaCancelado()) {
            for (int i = 0; i < items.length; i++) {
                if (items[i] != null && items[i].equals(item)) {
                    items[i] = null;
                    calcularTotal(); 
                    return true;
                }
            }
        }
    return true;
    }
}
