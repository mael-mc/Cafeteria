
package ec.edu.espoch.cafeandino.clases;

import ec.edu.espoch.cafeandino.enumeracion.Talla;


public class ItemPedido {
     public int identificador;
     public String nombreBebida;
     public Talla talla;
     public String [] extra;
     public double precio;
     public double descuentoPromocion;
     //constructor
    int length;

    public ItemPedido(int identificador, String nombreBebida, Talla talla) {
        this.identificador = identificador;
        this.nombreBebida = nombreBebida;
        this.talla = talla;
        extra = new String[3];
        this.precio =0.0;
        this.descuentoPromocion = 0.0;
    }
     
    ///metodo
    public boolean agregarExtra(String nombre){

        for(int i = 0; i< extra.length;i++){
            if(extra[i]== null){
                extra [i]= nombre;
                return true;
            }
        }
        return false;
    }
    public boolean cambiarTalla(Talla talla){
         if (talla != null) {
            this.talla = talla;
            return true;
        }
        return false;
    }
    public boolean eliminarExtra(String extra ){
        this.extra = new String[10]; // Reinicia el array de extras
        return true;
       
       
       
    }
    public double aplicarPromocion(Promocion promocion,Cliente cliente ){
        if (promocion != null && 
            this.nombreBebida.equals(promocion.getNombreBebida()) && 
            this.talla == promocion.getTalla()) {
            
            this.descuentoPromocion = this.precio * (promocion.getDescuento() / 100);
            return this.descuentoPromocion;
        }
        return 0.0;
        
    }
  
   
}
