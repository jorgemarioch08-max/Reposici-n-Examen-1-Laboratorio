package core;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class RentSystem extends JFrame implements ActionListener {
    private ArrayList<RentItem> items = new ArrayList<>();
    private JButton btnAgregar, btnRentar, btnSubmenu, btnImprimir, btnSalir;

    public RentSystem() {
        setTitle("Sistema de Renta Multimedia");
        setSize(400, 380);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBackground(new Color(0x333333));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel titulo = new JLabel("Renta Multimedia", SwingConstants.CENTER);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        panel.add(titulo);

        btnAgregar = crearBoton("Agregar Ítem", panel);
        btnRentar = crearBoton("Rentar", panel);
        btnSubmenu = crearBoton("Ejecutar Submenú", panel);
        btnImprimir = crearBoton("Mostrar Todo", panel);
        btnSalir = crearBoton("Salir", panel);

        add(panel);
        cargarEjemplos();
    }

    private void cargarEjemplos() {
        Movie m1 = new Movie(1, "Avengers: Doomsday", 60);
        m1.setFechaEstreno(2026, 12, 18);
        m1.setImagen(cargarImagen("imagenes/doomsday.png"));
        items.add(m1);

        Movie m2 = new Movie(2, "Wildwood", 60);
        m2.setFechaEstreno(2026, 10, 23);
        m2.setImagen(cargarImagen("imagenes/wildwood.png"));
        items.add(m2);

        Movie m3 = new Movie(3, "Star Wars: Episodio III - La venganza de los Sith", 35);
        m3.setFechaEstreno(2005, 5, 19);
        m3.setImagen(cargarImagen("imagenes/starwars3.png"));
        items.add(m3);

        Movie m4 = new Movie(4, "Mi pobre angelito", 35);
        m4.setFechaEstreno(1990, 11, 16);
        m4.setImagen(cargarImagen("imagenes/mipobreangelito.png"));
        items.add(m4);

        Game g1 = new Game(5, "Grand Theft Auto VI");
        g1.agregarEspecificacion("Mundo abierto: Leonida (Vice City)");
        g1.agregarEspecificacion("Dos protagonistas: Lucia y Jason");
        g1.setImagen(cargarImagen("imagenes/gta6.png"));
        items.add(g1);

        Game g2 = new Game(6, "Red Dead Redemption 2");
        g2.setFechaPublicacion(2018, 10, 26);
        g2.agregarEspecificacion("Mundo abierto del Viejo Oeste");
        g2.agregarEspecificacion("Desarrollado por Rockstar Games");
        g2.setImagen(cargarImagen("imagenes/rdr2.png"));
        items.add(g2);

        Game g3 = new Game(7, "Halo: Campaign Evolved");
        g3.agregarEspecificacion("Shooter en primera persona");
        g3.agregarEspecificacion("Remake de Halo: Combat Evolved");
        g3.setImagen(cargarImagen("imagenes/halo.png"));
        items.add(g3);

        Game g4 = new Game(8, "Forza Horizon 6");
        g4.agregarEspecificacion("Carreras en mundo abierto");
        g4.agregarEspecificacion("Ambientado en Japón");
        g4.setImagen(cargarImagen("imagenes/fh6.png"));
        items.add(g4);
    }

    private JButton crearBoton(String texto, JPanel panel) {
        JButton boton = new JButton(texto);
        boton.setBackground(new Color(0xE0E0E0));
        boton.setForeground(Color.BLACK);
        boton.setFocusPainted(false);
        boton.addActionListener(this);
        panel.add(boton);
        return boton;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAgregar)
            agregarItem();
        else if (e.getSource() == btnRentar)
            rentar();
        else if (e.getSource() == btnSubmenu)
            ejecutarSubmenu();
        else if (e.getSource() == btnImprimir)
            imprimirTodo();
        else if (e.getSource() == btnSalir)
            System.exit(0);
    }

    private RentItem buscar(int codigo) {
        for (RentItem item : items)
            if (item.getCodigo() == codigo)
                return item;
        return null;
    }

    private Integer pedirCodigo() {
        String txt = JOptionPane.showInputDialog(this, "Código del ítem:");
        if (txt == null)
            return null;
        try {
            return Integer.parseInt(txt.trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El código debe ser un número.");
            return null;
        }
    }

    private String elegirRuta() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccione la imagen del ítem");
        chooser.setFileFilter(new FileNameExtensionFilter("Imágenes", "jpg", "jpeg", "png", "gif"));
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION)
            return null;
        return chooser.getSelectedFile().getAbsolutePath();
    }

    private ImageIcon cargarImagen(String ruta) {
        if (ruta == null || !new File(ruta).exists())
            return null;
        ImageIcon icono = new ImageIcon(ruta);
        Image escalada = icono.getImage().getScaledInstance(120, 160, Image.SCALE_SMOOTH);
        return new ImageIcon(escalada);
    }

    private void agregarItem() {
        String[] tipos = {"Movie", "Game"};
        int tipo = JOptionPane.showOptionDialog(this, "¿Qué desea agregar?", "Agregar Ítem",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, tipos, tipos[0]);
        if (tipo == -1)
            return;

        Integer codigo = pedirCodigo();
        if (codigo == null)
            return;
        if (buscar(codigo) != null) {
            JOptionPane.showMessageDialog(this, "Ya existe un ítem con ese código.");
            return;
        }

        String nombre = JOptionPane.showInputDialog(this, "Nombre:");
        if (nombre == null || nombre.trim().isEmpty())
            return;

        RentItem item;
        try {
            if (tipo == 0) {
                double precio = Double.parseDouble(JOptionPane.showInputDialog(this, "Precio base de renta (Lps/día):"));
                Movie movie = new Movie(codigo, nombre.trim(), precio);
                String fecha = JOptionPane.showInputDialog(this, "Fecha de estreno (dd/MM/yyyy)\nDeje vacío para usar la fecha actual:");
                if (fecha != null && !fecha.trim().isEmpty()) {
                    String[] partes = fecha.trim().split("/");
                    movie.setFechaEstreno(Integer.parseInt(partes[2]), Integer.parseInt(partes[1]), Integer.parseInt(partes[0]));
                }
                item = movie;
            } else {
                item = new Game(codigo, nombre.trim());
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Datos inválidos.");
            return;
        }

        item.setImagen(cargarImagen(elegirRuta()));
        items.add(item);
        JOptionPane.showMessageDialog(this, "Ítem agregado.");
    }

    private void rentar() {
        Integer codigo = pedirCodigo();
        if (codigo == null)
            return;
        RentItem item = buscar(codigo);
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Item No Existe");
            return;
        }

        JOptionPane.showMessageDialog(this, item.toString(), item.getNombre(), JOptionPane.INFORMATION_MESSAGE, item.getImagen());
        try {
            int dias = Integer.parseInt(JOptionPane.showInputDialog(this, "Cantidad de días:"));
            if (dias <= 0) {
                JOptionPane.showMessageDialog(this, "Los días deben ser mayores a 0.");
                return;
            }
            JOptionPane.showMessageDialog(this, "Total a pagar por " + dias + " días: " + item.pagoRenta(dias) + " Lps");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Cantidad inválida.");
        }
    }

    private void ejecutarSubmenu() {
        Integer codigo = pedirCodigo();
        if (codigo == null)
            return;
        RentItem item = buscar(codigo);
        if (item == null)
            JOptionPane.showMessageDialog(this, "Item No Existe");
        else if (item instanceof MenuActions)
            ((MenuActions) item).submenu();
        else
            JOptionPane.showMessageDialog(this, "Este ítem no tiene submenú.");
    }

    private void imprimirTodo() {
        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay ítems registrados.");
            return;
        }

        JPanel contenedor = new JPanel(new GridLayout(0, 3, 10, 10));
        contenedor.setBackground(new Color(0x333333));
        contenedor.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (RentItem item : items)
            contenedor.add(crearTarjeta(item));

        JScrollPane scroll = new JScrollPane(contenedor);
        scroll.setPreferredSize(new Dimension(620, 420));

        JDialog dialogo = new JDialog(this, "Ítems registrados", true);
        dialogo.add(scroll);
        dialogo.pack();
        dialogo.setLocationRelativeTo(this);
        dialogo.setVisible(true);
    }

    private JPanel crearTarjeta(RentItem item) {
        JPanel tarjeta = new JPanel(new BorderLayout(5, 5));
        tarjeta.setBackground(new Color(0x444444));
        tarjeta.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblImagen = new JLabel(item.getImagen(), SwingConstants.CENTER);
        if (item.getImagen() == null) {
            lblImagen.setText("Sin imagen");
            lblImagen.setForeground(Color.WHITE);
            lblImagen.setPreferredSize(new Dimension(120, 160));
        }
        tarjeta.add(lblImagen, BorderLayout.CENTER);

        String texto = "<html><div style='width:120px'><b>" + item.getNombre() + "</b><br>Código: " + item.getCodigo() + "<br>";
        if (item instanceof Movie)
            texto += "Estado: " + ((Movie) item).getEstado() + "<br>Precio: " + item.getPrecioBase() + " Lps/día<br>Movie";
        else
            texto += "Precio: " + item.getPrecioBase() + " Lps/día<br>PS3 Game";
        texto += "</div></html>";

        JLabel lblInfo = new JLabel(texto, SwingConstants.CENTER);
        lblInfo.setForeground(Color.WHITE);
        tarjeta.add(lblInfo, BorderLayout.SOUTH);
        return tarjeta;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new RentSystem().setVisible(true);
            }
        });
    }
}
