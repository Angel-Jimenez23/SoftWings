package com.mycompany.puntodeventa;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import com.mycompany.dao.ProductoDAO;
import com.mycompany.modelo.Producto;
import java.util.List;
import com.mycompany.dao.VentaDAO;
import com.mycompany.modelo.Venta;

public class Ventas extends JFrame{


    private final Color NEGRO = new Color(22,22,22);
    private final Color GRIS = new Color(38,38,38);
    private final Color DORADO = new Color(212,175,55);
    private final Color BLANCO = Color.WHITE;
    private ProductoDAO productoDAO = new ProductoDAO();
    private VentaDAO ventaDAO = new VentaDAO();

    
    private JPanel panelMenu;
    private JPanel panelProductos;
    private JPanel panelVenta;
    private JPanel panelCategorias;


    private JTable tablaVenta;
    private DefaultTableModel modelo;


    private JLabel lblSubtotal;
    private JLabel lblTotal;

    public Ventas(){

        iniciarComponentes();

    }

    private void iniciarComponentes(){

        setTitle("365 Centro - Ventas");

        setSize(1450,820);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        crearPanelMenu();

        crearPanelCentro();

    }

private void crearPanelMenu(){

    panelMenu = new JPanel();

    panelMenu.setPreferredSize(new Dimension(220,820));

    panelMenu.setBackground(NEGRO);

    panelMenu.setLayout(null);

    JLabel titulo = new JLabel("365 CENTRO");

    titulo.setForeground(DORADO);

    titulo.setFont(new Font("Segoe UI",Font.BOLD,28));

    titulo.setBounds(30,20,180,40);

    panelMenu.add(titulo);
    

    JButton btnInicio = crearBoton("Inicio");

btnInicio.addActionListener(e -> {
    new MenuPrincipal().setVisible(true);
    dispose();
});

    btnInicio.setBounds(20,120,180,45);

    JButton btnVentas = crearBoton("Ventas");
btnVentas.setEnabled(false);

    btnVentas.setBounds(20,180,180,45);

    JButton btnProductos = crearBoton("Productos");
btnProductos.setBounds(20, 260, 180, 50);

btnProductos.addActionListener(e -> {
    Productos productos = new Productos();
    productos.setVisible(true);
    dispose(); 
});

    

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
    panelMenu.add(btnInicio);
    panelMenu.add(btnVentas);
    panelMenu.add(btnProductos);
    panelMenu.add(btnInventario);
    panelMenu.add(btnSalir);

    add(panelMenu,BorderLayout.WEST);

}
private JButton crearBoton(String texto){

    JButton boton = new JButton(texto);

    boton.setBackground(GRIS);

    boton.setForeground(BLANCO);

    boton.setFocusPainted(false);

    boton.setFont(new Font("Segoe UI",Font.BOLD,16));

    boton.setBorder(new LineBorder(DORADO));

    boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

    return boton;

}
private void crearPanelCentro() {

    JPanel centro = new JPanel(new BorderLayout());
    centro.setBackground(new Color(35,35,35));


    JLabel titulo = new JLabel("PUNTO DE VENTA");
    titulo.setForeground(Color.WHITE);
    titulo.setFont(new Font("Segoe UI",Font.BOLD,30));
    titulo.setBorder(new EmptyBorder(20,20,20,20));

    centro.add(titulo,BorderLayout.NORTH);

    
    JPanel contenido = new JPanel(new GridLayout(1,2,15,15));
    contenido.setBackground(new Color(35,35,35));
    contenido.setBorder(new EmptyBorder(10,15,15,15));

    JPanel izquierda = crearPanelProductos();

    JPanel derecha = crearPanelDetalle();

    contenido.add(izquierda);
    contenido.add(derecha);

    centro.add(contenido,BorderLayout.CENTER);

    add(centro,BorderLayout.CENTER);

}
private JPanel crearPanelProductos(){

    JPanel panel = new JPanel(new BorderLayout());

    panel.setBackground(new Color(45,45,45));



    JPanel arriba = new JPanel(new BorderLayout());

    arriba.setBackground(new Color(45,45,45));

    JLabel buscar = new JLabel("Buscar producto");

    buscar.setForeground(Color.WHITE);

    JTextField txtBuscar = new JTextField();

    arriba.add(buscar,BorderLayout.NORTH);

    arriba.add(txtBuscar,BorderLayout.CENTER);


    


    JPanel productos = new JPanel(new GridLayout(0,4,10,10));

productos.setBackground(new Color(45,45,45));

List<Producto> lista = productoDAO.listarProductosVenta();

for (Producto producto : lista) {

    productos.add(
            crearProducto(
        producto.getIdProducto(),
        producto.getNombre(),
        producto.getPrecio()
)
    );

}

    JScrollPane scroll = new JScrollPane(productos);

    panel.add(scroll,BorderLayout.CENTER);

    return panel;

}
private JButton crearCategoria(String texto){

    JButton boton = new JButton(texto);

    boton.setBackground(DORADO);

    boton.setForeground(Color.BLACK);

    boton.setFocusPainted(false);

    return boton;

}
private JButton crearProducto(int idProducto, String nombre, double precio){

    JButton boton = new JButton(

            "<html><center>"
                    +nombre+
            "<br><br>$"+
            precio+
            "</center></html>");

    boton.setFont(new Font("Segoe UI",Font.BOLD,15));

    boton.setBackground(new Color(60,60,60));

    boton.setForeground(Color.WHITE);

    boton.setBorder(new LineBorder(DORADO));

    boton.setFocusPainted(false);

    boton.addActionListener(e->{

        agregarProducto(idProducto, nombre, precio);

    });

    return boton;

}
private void agregarProducto(int idProducto, String nombre, double precio){

    for(int i=0;i<modelo.getRowCount();i++){

        if(modelo.getValueAt(i,1).equals(nombre)){

            int cantidad = (int) modelo.getValueAt(i, 2);

             cantidad++;

             modelo.setValueAt(cantidad, i, 2);

             modelo.setValueAt(cantidad * precio, i, 4);

            actualizarTotal();

            return;

        }

    }

    modelo.addRow(new Object[]{
        idProducto,
        nombre,
        1,
        precio,
        precio
});

    actualizarTotal();

}
private void actualizarTotal(){

    double subtotal = 0;

    for(int i=0;i<modelo.getRowCount();i++){

        subtotal += (double) modelo.getValueAt(i,4);

    }

    lblSubtotal.setText(String.format("Subtotal: $%.2f",subtotal));

    lblTotal.setText(String.format("TOTAL: $%.2f",subtotal));

}
private JPanel crearPanelDetalle() {

    JPanel panel = new JPanel(new BorderLayout());

    panel.setBackground(new Color(40,40,40));


    JLabel titulo = new JLabel("DETALLE DE VENTA");

    titulo.setForeground(Color.WHITE);

    titulo.setFont(new Font("Segoe UI",Font.BOLD,22));

    titulo.setBorder(new EmptyBorder(15,15,15,15));

    panel.add(titulo,BorderLayout.NORTH);


    String columnas[] = {"ID","Producto","Cant.","Precio","Total"};

    modelo = new DefaultTableModel(columnas,0){

        @Override
        public boolean isCellEditable(int fila,int columna){

            return false;

        }

    };
    

    tablaVenta = new JTable(modelo);
    tablaVenta.getColumnModel().getColumn(0).setMinWidth(0);
tablaVenta.getColumnModel().getColumn(0).setMaxWidth(0);
tablaVenta.getColumnModel().getColumn(0).setWidth(0);

    tablaVenta.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
tablaVenta.getTableHeader().setBackground(DORADO);
tablaVenta.getTableHeader().setForeground(Color.BLACK);

tablaVenta.setFont(new Font("Segoe UI", Font.PLAIN, 14));
tablaVenta.setRowHeight(30);
tablaVenta.setSelectionBackground(new Color(212,175,55));

    JScrollPane scroll = new JScrollPane(tablaVenta);

    panel.add(scroll,BorderLayout.CENTER);


    JPanel inferior = new JPanel();

    inferior.setBackground(new Color(40,40,40));

    inferior.setLayout(new GridLayout(4,1,5,5));

    lblSubtotal = new JLabel("Subtotal: $0.00");
lblSubtotal.setForeground(Color.WHITE);
lblSubtotal.setFont(new Font("Segoe UI", Font.PLAIN,18));

lblTotal = new JLabel("TOTAL: $0.00");
lblTotal.setForeground(DORADO);
lblTotal.setFont(new Font("Segoe UI", Font.BOLD,22));

    lblTotal.setForeground(DORADO);

    lblTotal.setFont(new Font("Segoe UI",Font.BOLD,22));

    JButton btnCancelar = new JButton("Cancelar");

    JButton btnCobrar = new JButton("Cobrar");

    btnCancelar.setBackground(Color.RED);

    btnCancelar.setForeground(Color.WHITE);

    btnCobrar.setBackground(new Color(0,150,0));

    btnCobrar.setForeground(Color.WHITE);

    inferior.add(lblSubtotal);
    inferior.add(lblTotal);

    inferior.add(btnCancelar);

    inferior.add(btnCobrar);

    panel.add(inferior,BorderLayout.SOUTH);


    btnCancelar.addActionListener(e->limpiarVenta());

    btnCobrar.addActionListener(e->cobrar());

    return panel;

}
private void limpiarVenta(){

    modelo.setRowCount(0);

    lblTotal.setText("TOTAL: $0.00");

}
private void cobrar(){

    if(modelo.getRowCount()==0){

        JOptionPane.showMessageDialog(this,"No hay productos.");

        return;

    }
    Venta venta = new Venta();

double total = 0;

for (int i = 0; i < modelo.getRowCount(); i++) {

    total += (double) modelo.getValueAt(i, 4);

}

venta.setTotal(total);

int idVenta = ventaDAO.registrarVenta(venta);

for (int i = 0; i < modelo.getRowCount(); i++) {

    int idProducto = (int) modelo.getValueAt(i, 0);

    int cantidad = (int) modelo.getValueAt(i, 2);

    double precio = (double) modelo.getValueAt(i, 3);

    boolean detalleGuardado = ventaDAO.registrarDetalle(
            idVenta,
            idProducto,
            cantidad,
            precio
    );

    if (!detalleGuardado) {

        JOptionPane.showMessageDialog(
                this,
                "Error al guardar el detalle de la venta.");

        return;

    }

}

    JOptionPane.showMessageDialog(
        this,
        "Venta realizada correctamente.\n\n"
        + "Folio: " + idVenta
);

limpiarVenta();

limpiarVenta();
}
}
