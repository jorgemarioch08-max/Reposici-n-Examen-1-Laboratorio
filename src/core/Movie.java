package core;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class Movie extends RentItem {
    private Calendar fechaEstreno;

    public Movie(int codigo, String nombre, double precioBase) {
        super(codigo, nombre, precioBase);
        fechaEstreno = Calendar.getInstance();
    }

    //Getter
    public Calendar getFechaEstreno() {
        return fechaEstreno;
    }

    public String getEstado() {
        Calendar limite = (Calendar) fechaEstreno.clone();
        limite.add(Calendar.MONTH, 3);
        if (Calendar.getInstance().compareTo(limite) <= 0)
            return "ESTRENO";
        return "NORMAL";
    }

    //Setters
    public void setFechaEstreno(int year, int mes, int dia) {
        fechaEstreno.set(year, mes - 1, dia);
    }

    @Override
    public double pagoRenta(int dias) {
        double total = precioBase * dias;
        if (getEstado().equals("ESTRENO") && dias > 2) {
            total += 50 * (dias - 2);
        } else if (getEstado().equals("NORMAL") && dias > 5) {
            total += 30 * (dias - 5);
        }
        return total;
    }

    @Override
    public String toString() {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        return super.toString() + "\nEstreno: " + formato.format(fechaEstreno.getTime()) + "\nEstado: " + getEstado() + " – Movie";
    }
}