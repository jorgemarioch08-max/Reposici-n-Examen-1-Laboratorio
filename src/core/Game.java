package core;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import javax.swing.JOptionPane;

public class Game extends RentItem implements MenuActions {
    private Calendar fechaPublicacion;
    private ArrayList<String> especificaciones;

    public Game(int codigo, String nombre) {
        super(codigo, nombre, 20);
        especificaciones = new ArrayList<>();
        fechaPublicacion = Calendar.getInstance();
    }

    public void setFechaPublicacion(int year, int mes, int dia) {
        fechaPublicacion.set(year, mes-1, dia);
    }

    public void agregarEspecificacion(String spec) {
        especificaciones.add(spec);
    }

    public void listEspecificaciones(){
        if (especificaciones.isEmpty()){
            JOptionPane.showMessageDialog(null, "No hay especificaciones");
        }
        else{
            JOptionPane.showMessageDialog(null, listar(0), "Especificaciones", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private String listar(int i){
        if (i==especificaciones.size()){
            return "";
        }
        return (i+1)+". "+especificaciones.get(i)+"\n" +listar(i+1);
    }

    @Override
    public double pagoRenta(int dias) {
        return precioBase*dias;
    }

    @Override
    public void submenu() {
        String menu = "1. Actualizar fecha de publicación\n2. Agregar especificación\n3. Ver especificaciones";
        String opcion = JOptionPane.showInputDialog(null, menu, "Submenú - " + nombre, JOptionPane.QUESTION_MESSAGE);
        if (opcion == null)
            return;
        try {
            ejecutarOpcion(Integer.parseInt(opcion.trim()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Opción inválida.");
        }
    }

    @Override
    public void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                try {
                    int year = Integer.parseInt(JOptionPane.showInputDialog("Año:"));
                    int mes = Integer.parseInt(JOptionPane.showInputDialog("Mes (1-12):"));
                    int dia = Integer.parseInt(JOptionPane.showInputDialog("Día:"));
                    setFechaPublicacion(year, mes, dia);
                    JOptionPane.showMessageDialog(null, "Fecha actualizada.");
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Fecha inválida.");
                }
                break;
            case 2:
                String spec = JOptionPane.showInputDialog("Especificación:");
                if (spec != null && !spec.trim().isEmpty()) {
                    agregarEspecificacion(spec.trim());
                    JOptionPane.showMessageDialog(null, "Especificación agregada.");
                }
                break;
            case 3:
                listEspecificaciones();
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opción inválida.");
        }
    }

    @Override
    public String toString() {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        return super.toString() + " | Publicación: " + formato.format(fechaPublicacion.getTime()) + " – PS3 Game";
    }
}
