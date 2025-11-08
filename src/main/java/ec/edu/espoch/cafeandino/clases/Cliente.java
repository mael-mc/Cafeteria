
package ec.edu.espoch.cafeandino.clases;

public class Cliente {
    //atributos
    public int identificador;
    public String nombre;
    public String direccion;
    public String RUC;
    
    public Cliente(int identificador, String nombre, String direccion, String RUC) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.direccion = direccion;
        this.RUC = RUC;
    }
    
}
