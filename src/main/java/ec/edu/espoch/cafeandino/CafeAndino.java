
package ec.edu.espoch.cafeandino;

import ec.edu.espoch.cafeandino.clases.Cliente;
import ec.edu.espoch.cafeandino.clases.ItemPedido;
import ec.edu.espoch.cafeandino.clases.Pedido;
import ec.edu.espoch.cafeandino.clases.Promocion;
import ec.edu.espoch.cafeandino.enumeracion.EstadoPedido;
import ec.edu.espoch.cafeandino.enumeracion.Talla;

public class CafeAndino {

    public static void main(String[] args) {
        System.out.println("Sistema Cafe Andino");
        //promocion
        Promocion promocion= new Promocion(1001, "promocion de lanzamiento", "latte", Talla.MEDIANO, true, 15.0, "21-10-2026");
        System.out.println("Promocion: "+promocion.descripcion);
        System.out.println("Aplica a : "+promocion.nombreBebida+" "+promocion.talla);
        //Cliente
        Cliente cliente =new Cliente(1,"Juan","Calle Principal labaka", "22003338");
        System.out.println("Cliente: "+cliente.nombre);
        System.out.println("RUC: "+cliente.RUC);
        //ItemPedido
        ItemPedido itemPedidoUno = new ItemPedido(1, "latte", Talla.PEQUENO);
        itemPedidoUno.agregarExtra("avena");
        //itemPedidoUno.agregarExtra("galleta");
        itemPedidoUno.precio = 4.50;
        System.out.println("Item: "+itemPedidoUno.nombreBebida+"  "+itemPedidoUno.talla+" "+itemPedidoUno.precio);
        
          System.out.print("Extras: ");
          boolean tieneExtras = false;
          for (int i = 0; i < itemPedidoUno.extra.length; i++) {
              if (itemPedidoUno.extra[i] != null) {
                  if (tieneExtras) System.out.print(", ");
                  System.out.print(itemPedidoUno.extra[i]);
                  tieneExtras = true;
              }
          }
          if (!tieneExtras) System.out.print("Ninguno");
          System.out.println();
        ItemPedido itemDos = new ItemPedido(2, "Espresso", Talla.GRANDE);
        itemDos.agregarExtra("leche entera");
        itemDos.agregarExtra("canela");
        itemDos.precio = 3.00;
        System.out.println("Item: "+itemDos.nombreBebida+"  "+itemDos.talla+"  "+itemDos.precio);
        System.out.println("Extras: ");
        for (int i = 0; i < itemDos.extra.length; i++) {
            if (itemDos.extra[i] != null) {
              if (tieneExtras) System.out.print(", ");
                  System.out.print(itemDos.extra[i]);
                  tieneExtras = true;
              }
          }
          if (!tieneExtras) System.out.print("Ninguno");
        System.out.println();
        System.out.println("Precio: "+itemPedidoUno.precio);
        
        Pedido pedido = new Pedido(EstadoPedido.CREADO);
        pedido.identificacion = 1;
        pedido.fecha = "2025-10-26";
        //agregar items
        pedido.agregarItems(itemPedidoUno);
        pedido.agregarItems(itemDos);
     //total
        pedido.calcularTotal();
        System.out.println("Pedido#"+pedido.identificacion);
        System.out.println("Estado: "+pedido.estadoPedido);
        System.out.println("Total: $"+pedido.total);
      }
}
    
    
    
        
        

            
