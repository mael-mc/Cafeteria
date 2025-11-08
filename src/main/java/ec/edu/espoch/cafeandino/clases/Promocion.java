
package ec.edu.espoch.cafeandino.clases;

import ec.edu.espoch.cafeandino.enumeracion.Talla;

public class Promocion {
    public int  identificador;
    public String descripcion;
    public String nombreBebida;
    public Talla talla;
    public boolean SoloUnCliente;
    public double descuento;
    public String fecha;
    //constructor

    public Promocion(int identificador, String descripcion, String nombreBebida, Talla talla, boolean SoloUnCliente, double descuento, String fecha) {
        this.identificador = identificador;
        this.descripcion = descripcion;
        this.nombreBebida = nombreBebida;
        this.talla = talla;
        this.SoloUnCliente = SoloUnCliente;
        this.descuento = descuento;
        this.fecha = fecha;
    }
    public int getIdentificador() { return identificador; }
    public void setIdentificador(int identificador) { this.identificador = identificador; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    
    public String getNombreBebida() { return nombreBebida; }
    public void setNombreBebida(String nombreBebida) { this.nombreBebida = nombreBebida; }
    
    public Talla getTalla() { return talla; }
    public void setTalla(Talla talla) { this.talla = talla; }
    
    public boolean isSoloUnCliente() { return SoloUnCliente; }
    public void setSoloUnCliente(boolean SoloUnCliente) { this.SoloUnCliente = SoloUnCliente; }
    
    public double getDescuento(){return descuento;}
    public void setDescuento(double descuento){this.descuento=descuento;}
    
}
