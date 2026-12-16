package core;

import javax.swing.ImageIcon;

public abstract class RentItem {
    protected int codigo;
    protected String nombre;
    protected double precioBase;
    protected int copias;
    protected ImageIcon imagen;

    public RentItem(int codigo, String nombre, double precioBase) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.copias = 0;
    }

    //Getters
    public int getCodigo() {
        return codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public double getPrecioBase() {
        return precioBase;
    }
    public int getCopias() {
        return copias;
    }
    public ImageIcon getImagen() {
        return imagen;
    }

    //Setters
    public void setImagen(ImageIcon imagen) {
        this.imagen = imagen;
    }

    @Override
    public String toString() {
        return "Codigo: " +codigo+ "\nNombre: " +nombre+ "\nPrecio: " +precioBase + " Lps.\nCopias: " +copias;
    }

    public abstract double pagoRenta(int dias);
}
