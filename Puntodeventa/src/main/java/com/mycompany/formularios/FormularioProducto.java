package com.mycompany.formularios;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import com.mycompany.dao.ProductoDAO;
import com.mycompany.modelo.Producto;
import javax.swing.JOptionPane;
import com.mycompany.puntodeventa.Productos;

public class FormularioProducto extends JDialog {

    private final Color NEGRO = new Color(22,22,22);
    private final Color GRIS = new Color(38,38,38);
    private final Color DORADO = new Color(212,175,55);
    private final Color BLANCO = Color.WHITE;
    private ProductoDAO productoDAO = new ProductoDAO();
    private Productos ventanaProductos;
    private Producto productoEditar = null;

    private JTextField txtNombre;
    private JTextField txtPrecio;

    private JComboBox<String> cbCategoria;
    private JComboBox<String> cbDisponible;
    private JComboBox<String> cbEstado;

    private JButton btnGuardar;
    private JButton btnCancelar;

    public FormularioProducto(Productos ventanaProductos) {

    this.ventanaProductos = ventanaProductos;

    iniciarComponentes();

    setTitle("Nuevo Producto");

}
    public FormularioProducto(Productos ventanaProductos, Producto producto) {

    this.ventanaProductos = ventanaProductos;
    this.productoEditar = producto;

    iniciarComponentes();

    setTitle("Editar Producto");

    cargarDatosProducto();

}
    private void cargarDatosProducto() {

    txtNombre.setText(productoEditar.getNombre());

    cbCategoria.setSelectedItem(productoEditar.getCategoria());

    txtPrecio.setText(String.valueOf(productoEditar.getPrecio()));

    cbDisponible.setSelectedItem(productoEditar.getDisponible());

    cbEstado.setSelectedItem(productoEditar.getEstado());

}

    private void iniciarComponentes(){

        setTitle("Nuevo Producto");

        setSize(430,470);

        setLocationRelativeTo(getParent());

        setResizable(false);

        getContentPane().setBackground(NEGRO);

        setLayout(null);

        JLabel titulo = new JLabel("NUEVO PRODUCTO");

        titulo.setFont(new Font("Segoe UI",Font.BOLD,24));

        titulo.setForeground(DORADO);

        titulo.setBounds(90,20,250,35);

        add(titulo);

        agregarEtiqueta("Nombre",40,80);

        txtNombre = crearTextField();

        txtNombre.setBounds(40,110,340,35);

        add(txtNombre);

        agregarEtiqueta("Categoría",40,160);

        cbCategoria = new JComboBox<>(new String[]{
                "Comida",
                "Bebidas",
                "Postres"
        });

        configurarCombo(cbCategoria);

        cbCategoria.setBounds(40,190,340,35);

        add(cbCategoria);

        agregarEtiqueta("Precio",40,240);

        txtPrecio = crearTextField();

        txtPrecio.setBounds(40,270,340,35);

        add(txtPrecio);

        agregarEtiqueta("Disponible",40,320);

        cbDisponible = new JComboBox<>(new String[]{
                "Sí",
                "No"
        });

        configurarCombo(cbDisponible);

        cbDisponible.setBounds(40,350,160,35);

        add(cbDisponible);

        agregarEtiqueta("Estado",220,320);

        cbEstado = new JComboBox<>(new String[]{
                "Activo",
                "Inactivo"
        });

        configurarCombo(cbEstado);

        cbEstado.setBounds(220,350,160,35);

        add(cbEstado);

        btnGuardar = new JButton("Guardar");

        btnGuardar.setBounds(80,405,110,35);

        btnGuardar.setBackground(DORADO);

        btnGuardar.setForeground(Color.BLACK);

        btnGuardar.setFocusPainted(false);

        add(btnGuardar);
        btnGuardar.addActionListener(e -> guardarProducto());

        btnCancelar = new JButton("Cancelar");

        btnCancelar.setBounds(220,405,110,35);

        btnCancelar.setBackground(GRIS);

        btnCancelar.setForeground(BLANCO);

        btnCancelar.setFocusPainted(false);

        btnCancelar.setBorder(new LineBorder(DORADO));

        btnCancelar.addActionListener(e -> dispose());

        add(btnCancelar);

    }
    private void guardarProducto() {

    String nombre = txtNombre.getText().trim();
    String categoria = cbCategoria.getSelectedItem().toString();
    String precioTexto = txtPrecio.getText().trim();
    String disponible = cbDisponible.getSelectedItem().toString();
    String estado = cbEstado.getSelectedItem().toString();

    if (nombre.isEmpty()) {

        JOptionPane.showMessageDialog(this,
                "Ingrese el nombre del producto.");

        txtNombre.requestFocus();
        return;
    }

    if (precioTexto.isEmpty()) {

        JOptionPane.showMessageDialog(this,
                "Ingrese el precio.");

        txtPrecio.requestFocus();
        return;
    }

    double precio;

    try {

        precio = Double.parseDouble(precioTexto);

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "El precio debe ser un número.");

        txtPrecio.requestFocus();
        return;
    }

    if (precio <= 0) {

        JOptionPane.showMessageDialog(this,
                "El precio debe ser mayor que cero.");

        txtPrecio.requestFocus();
        return;
    }

    Producto producto = new Producto();

    producto.setNombre(nombre);
    producto.setCategoria(categoria);
    producto.setPrecio(precio);
    producto.setDisponible(disponible);
    producto.setEstado(estado);

    boolean correcto;

    if (productoEditar == null) {

        // NUEVO PRODUCTO
        correcto = productoDAO.agregarProducto(producto);

        if (correcto) {

            JOptionPane.showMessageDialog(this,
                    "Producto agregado correctamente.");

        }

    } else {

        // EDITAR PRODUCTO
        producto.setIdProducto(productoEditar.getIdProducto());

        correcto = productoDAO.actualizarProducto(producto);

        if (correcto) {

            JOptionPane.showMessageDialog(this,
                    "Producto actualizado correctamente.");

        }

    }

    if (correcto) {

        ventanaProductos.cargarProductos();

        dispose();

    } else {

        JOptionPane.showMessageDialog(this,
                "No fue posible guardar el producto.");

    }

}

    private JTextField crearTextField(){

        JTextField txt = new JTextField();

        txt.setFont(new Font("Segoe UI",Font.PLAIN,15));

        return txt;

    }

    private void agregarEtiqueta(String texto,int x,int y){

        JLabel lbl = new JLabel(texto);

        lbl.setForeground(BLANCO);

        lbl.setFont(new Font("Segoe UI",Font.BOLD,15));

        lbl.setBounds(x,y,150,25);

        add(lbl);

    }

    private void configurarCombo(JComboBox<String> combo){

        combo.setFont(new Font("Segoe UI",Font.PLAIN,15));

        combo.setBackground(Color.WHITE);

    }

}