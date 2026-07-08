package com.mycompany.puntodeventa;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import com.mycompany.dao.ProductoDAO;
import com.mycompany.modelo.Producto;
import java.util.List;
import com.mycompany.formularios.FormularioProducto;


public class Productos extends JFrame {


    private final Color NEGRO = new Color(22,22,22);
    private final Color GRIS = new Color(38,38,38);
    private final Color DORADO = new Color(212,175,55);
    private final Color BLANCO = Color.WHITE;


    private JTable tablaProductos;
    private DefaultTableModel modelo;
    private JTextField txtBuscar;
    private ProductoDAO productoDAO = new ProductoDAO();

    public Productos(){

    iniciarComponentes();

    cargarProductos();

}
    public void cargarProductos(){

    modelo.setRowCount(0);

    List<Producto> lista = productoDAO.listarProductos();

    for(Producto p : lista){

        modelo.addRow(new Object[]{

            p.getIdProducto(),
            p.getNombre(),
            p.getCategoria(),
            p.getPrecio(),
            p.getDisponible(),
            p.getEstado()

        });

    }

}
    private void iniciarComponentes(){

    setTitle("365 Centro - Productos");

    setSize(1450,820);

    setLocationRelativeTo(null);

    setDefaultCloseOperation(EXIT_ON_CLOSE);

    setLayout(new BorderLayout());

    crearMenu();

    crearCentro();

}
    
private void crearMenu(){

    JPanel menu = new JPanel();

    menu.setPreferredSize(new Dimension(220,820));

    menu.setBackground(NEGRO);

    menu.setLayout(null);

    JLabel logo = new JLabel("365 CENTRO");

    logo.setForeground(DORADO);

    logo.setFont(new Font("Segoe UI",Font.BOLD,26));

    logo.setBounds(30,30,180,40);

    menu.add(logo);

    JButton btnInicio = crearBoton("Inicio");
    btnInicio.setBounds(20,120,180,45);

    btnInicio.addActionListener(e->{

        new MenuPrincipal().setVisible(true);

        dispose();

    });

    JButton btnVentas = crearBoton("Ventas");
    btnVentas.setBounds(20,180,180,45);

    btnVentas.addActionListener(e->{

        new Ventas().setVisible(true);

        dispose();

    });

    JButton btnProductos = crearBoton("Productos");
    btnProductos.setBounds(20,240,180,45);

    btnProductos.setEnabled(false);

    JButton btnInventario = crearBoton("Inventario");
    btnInventario.setBounds(20,300,180,45);

    btnInventario.addActionListener(e->{

        JOptionPane.showMessageDialog(this,
                "Módulo en construcción, "
                        + "se desbloqua con suscripcion de "
                        + "100 dls");

    });

    JButton btnSalir = crearBoton("Cerrar Sesión");
        btnSalir.setBounds(20,620,180,50);

        btnSalir.addActionListener(e -> {

            Login login = new Login();
            login.setVisible(true);

            dispose();

        });

    menu.add(btnInicio);
    menu.add(btnVentas);
    menu.add(btnProductos);
    menu.add(btnInventario);
    menu.add(btnSalir);

    add(menu,BorderLayout.WEST);

}
private JButton crearBoton(String texto){

    JButton boton = new JButton(texto);

    boton.setBackground(GRIS);

    boton.setForeground(BLANCO);

    boton.setFocusPainted(false);

    boton.setBorder(new LineBorder(DORADO));

    boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

    boton.setFont(new Font("Segoe UI",Font.BOLD,16));

    return boton;

}

private void crearCentro(){

    JPanel centro = new JPanel();
    centro.setLayout(null);
    centro.setBackground(new Color(30,30,30));


    JLabel titulo = new JLabel("GESTIÓN DE PRODUCTOS");

    titulo.setForeground(BLANCO);

    titulo.setFont(new Font("Segoe UI",Font.BOLD,30));

    titulo.setBounds(30,20,400,40);

    centro.add(titulo);


    JLabel lblBuscar = new JLabel("Buscar:");

    lblBuscar.setForeground(BLANCO);

    lblBuscar.setFont(new Font("Segoe UI",Font.BOLD,16));

    lblBuscar.setBounds(35,90,70,30);

    centro.add(lblBuscar);

    txtBuscar = new JTextField();

    txtBuscar.setFont(new Font("Segoe UI",Font.PLAIN,16));

    txtBuscar.setBounds(110,90,350,35);

    centro.add(txtBuscar);


    JButton btnNuevo = new JButton("+ Nuevo Producto");

    btnNuevo.setBounds(490,90,180,35);

    btnNuevo.setBackground(DORADO);

    btnNuevo.setForeground(Color.BLACK);

    btnNuevo.setFocusPainted(false);

    btnNuevo.setFont(new Font("Segoe UI",Font.BOLD,15));
    btnNuevo.addActionListener(e -> {

    FormularioProducto formulario =
            new FormularioProducto(this);

    formulario.setVisible(true);

});

    centro.add(btnNuevo);
    JButton btnEditar = new JButton("Editar");

btnEditar.setBounds(690,90,120,35);

btnEditar.setBackground(DORADO);

btnEditar.setForeground(Color.BLACK);

btnEditar.setFocusPainted(false);

centro.add(btnEditar);
btnEditar.addActionListener(e -> editarProducto());

JButton btnEstado = new JButton("Cambiar Estado");

btnEstado.setBounds(830,90,180,35);

btnEstado.setBackground(DORADO);

btnEstado.setForeground(Color.BLACK);

btnEstado.setFocusPainted(false);

centro.add(btnEstado);

btnEstado.addActionListener(e -> cambiarEstado());


    String columnas[] = {

        "ID",
        "Producto",
        "Categoría",
        "Precio",
        "Disponible",
        "Estado"

    };

    modelo = new DefaultTableModel(columnas,0);

    tablaProductos = new JTable(modelo);

    tablaProductos.setRowHeight(28);

    tablaProductos.setFont(new Font("Segoe UI",Font.PLAIN,14));

    tablaProductos.getTableHeader().setFont(new Font("Segoe UI",Font.BOLD,14));

    JScrollPane scroll = new JScrollPane(tablaProductos);

    scroll.setBounds(35,150,1120,520);

    centro.add(scroll);

    add(centro,BorderLayout.CENTER);

}
private void editarProducto() {

    int fila = tablaProductos.getSelectedRow();

    if (fila == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Seleccione un producto."
        );

        return;
    }

    Producto producto = new Producto();

    producto.setIdProducto(
            Integer.parseInt(tablaProductos.getValueAt(fila, 0).toString()));

    producto.setNombre(
            tablaProductos.getValueAt(fila, 1).toString());

    producto.setCategoria(
            tablaProductos.getValueAt(fila, 2).toString());

    producto.setPrecio(
            Double.parseDouble(tablaProductos.getValueAt(fila, 3).toString()));

    producto.setDisponible(
            tablaProductos.getValueAt(fila, 4).toString());

    producto.setEstado(
            tablaProductos.getValueAt(fila, 5).toString());

    FormularioProducto formulario =
            new FormularioProducto(this, producto);

    formulario.setVisible(true);

}
private void cambiarEstado(){

    int fila = tablaProductos.getSelectedRow();

    if(fila == -1){

        JOptionPane.showMessageDialog(
                this,
                "Seleccione un producto.");

        return;

    }

    int id = Integer.parseInt(
            tablaProductos.getValueAt(fila,0).toString());

    String estadoActual =
            tablaProductos.getValueAt(fila,5).toString();

    String nuevoEstado;

    if(estadoActual.equals("Activo")){

        nuevoEstado = "Inactivo";

    }else{

        nuevoEstado = "Activo";

    }

    int opcion = JOptionPane.showConfirmDialog(
            this,
            "¿Desea cambiar el estado del producto a "
                    + nuevoEstado + "?",
            "Confirmar",
            JOptionPane.YES_NO_OPTION);

    if(opcion == JOptionPane.YES_OPTION){

        ProductoDAO dao = new ProductoDAO();

        if(dao.cambiarEstado(id,nuevoEstado)){

            cargarProductos();

            JOptionPane.showMessageDialog(
                    this,
                    "Estado actualizado correctamente.");

        }

    }

}

}
