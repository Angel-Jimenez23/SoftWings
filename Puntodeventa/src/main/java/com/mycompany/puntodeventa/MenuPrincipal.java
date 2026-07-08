package com.mycompany.puntodeventa;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {

        setTitle("365 Centro - Menú Principal");
        setSize(1300, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Color dorado = new Color(212, 175, 55);
        Color fondo = new Color(20,20,20);

        JPanel principal = new JPanel(new BorderLayout());

        // MENÚ IZQUIERDO
        JPanel menu = new JPanel();
        menu.setPreferredSize(new Dimension(220,750));
        menu.setBackground(fondo);
        menu.setLayout(null);

        JLabel logo = new JLabel("<html><center>365<br>CENTRO</center></html>");
        logo.setForeground(dorado);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        logo.setBounds(40,20,150,80);

        JButton btnInicio = crearBoton("Inicio");
        btnInicio.setBounds(20,120,180,50);

        JButton btnVentas = crearBoton("Ventas");
        btnVentas.setBounds(20,190,180,50);
        btnVentas.addActionListener(e -> {

    Ventas ventas = new Ventas();

    ventas.setVisible(true);

    dispose();

});

        JButton btnProductos = crearBoton("Productos");
btnProductos.setBounds(20, 260, 180, 50);

btnProductos.addActionListener(e -> {
    Productos productos = new Productos();
    productos.setVisible(true);
    dispose(); 
});

add(btnProductos);
    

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

        menu.add(logo);
        menu.add(btnInicio);
        menu.add(btnVentas);
        menu.add(btnProductos);
        menu.add(btnInventario);
        menu.add(btnSalir);

        
        JPanel centro = new JPanel();
        centro.setBackground(new Color(35,35,35));
        centro.setLayout(null);

        JLabel titulo = new JLabel("Bienvenido, Administrador");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 30));
        titulo.setBounds(50,40,500,40);

        JLabel subtitulo = new JLabel("Selecciona una opción del menú");
        subtitulo.setForeground(Color.LIGHT_GRAY);
        subtitulo.setBounds(50,80,300,25);

        centro.add(titulo);
        centro.add(subtitulo);

        centro.add(crearTarjeta(
                "VENTAS",
                "Ir a ventas",
                80,
                180));

        centro.add(crearTarjeta(
                "PRODUCTOS",
                "Administrar productos",
                420,
                180));

        centro.add(crearTarjeta(
                "INVENTARIO",
                "Control de existencias",
                760,
                180));

        principal.add(menu, BorderLayout.WEST);
        principal.add(centro, BorderLayout.CENTER);

        add(principal);
    }

    private JButton crearBoton(String texto){

        JButton boton = new JButton(texto);

        boton.setBackground(new Color(35,35,35));
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(new LineBorder(new Color(212,175,55),1));
        boton.setFont(new Font("Segoe UI", Font.BOLD, 16));

        return boton;
    }

    private JPanel crearTarjeta(
            String titulo,
            String descripcion,
            int x,
            int y){

        JPanel panel = new JPanel();
        panel.setLayout(null);

        panel.setBounds(x,y,250,250);

        panel.setBackground(new Color(45,45,45));

        panel.setBorder(
                new LineBorder(
                        new Color(212,175,55),
                        1));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setBounds(50,90,180,30);

        JLabel lblDesc = new JLabel(descripcion);
        lblDesc.setForeground(Color.LIGHT_GRAY);
        lblDesc.setBounds(40,140,180,25);

        panel.add(lblTitulo);
        panel.add(lblDesc);

        return panel;
    }
}