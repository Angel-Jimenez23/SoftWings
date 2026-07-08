package com.mycompany.puntodeventa;

import javax.swing.*;
import java.awt.*;
import com.mycompany.conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Login extends JFrame {

    JTextField txtUsuario;
    JPasswordField txtPassword;
    JButton btnLogin;

    public Login() {

        setTitle("365 Centro - Login");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel principal = new JPanel(new GridLayout(1, 2));

        
        JPanel izquierda = new JPanel();
        izquierda.setBackground(new Color(20, 20, 20));
        izquierda.setLayout(new BorderLayout());

        JLabel logo = new JLabel(
                "<html><center><h1 style='color:#D4AF37;'>365</h1>"
                + "<h2 style='color:white;'>CENTRO</h2>"
                + "<p style='color:white;'>RESTAURANTE - BAR</p></center></html>",
                SwingConstants.CENTER);

        izquierda.add(logo, BorderLayout.CENTER);

        
        JPanel derecha = new JPanel();
        derecha.setBackground(new Color(15, 15, 15));
        derecha.setLayout(null);

        JLabel titulo = new JLabel("INICIAR SESIÓN");
        titulo.setForeground(new Color(212, 175, 55));
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titulo.setBounds(140, 70, 300, 40);

        JLabel lblUsuario = new JLabel("Usuario");
        lblUsuario.setForeground(Color.WHITE);
        lblUsuario.setBounds(80, 150, 100, 25);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(80, 180, 300, 40);

        JLabel lblPass = new JLabel("Contraseña");
        lblPass.setForeground(Color.WHITE);
        lblPass.setBounds(80, 240, 100, 25);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(80, 270, 300, 40);

        JCheckBox recordar = new JCheckBox("Recordar sesión");
        recordar.setForeground(Color.WHITE);
        recordar.setBackground(new Color(15, 15, 15));
        recordar.setBounds(80, 330, 150, 30);

        btnLogin = new JButton("INICIAR SESIÓN");
        btnLogin.setBackground(new Color(212, 175, 55));
        btnLogin.setBounds(80, 400, 300, 50);

        btnLogin.addActionListener(e -> login());

        derecha.add(titulo);
        derecha.add(lblUsuario);
        derecha.add(txtUsuario);
        derecha.add(lblPass);
        derecha.add(txtPassword);
        derecha.add(recordar);
        derecha.add(btnLogin);

        principal.add(izquierda);
        principal.add(derecha);

        add(principal);
    }

 private void login() {

    String usuario = txtUsuario.getText().trim();
    String password = String.valueOf(txtPassword.getPassword()).trim();

    String sql = "SELECT * FROM usuarios "
               + "WHERE usuario = ? "
               + "AND contrasena = ? "
               + "AND estado = 'Activo'";

    try {

        Connection cn = Conexion.conectar();

        PreparedStatement ps = cn.prepareStatement(sql);

        ps.setString(1, usuario);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            MenuPrincipal menu = new MenuPrincipal();
            menu.setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Usuario o contraseña incorrectos."
            );

        }

        rs.close();
        ps.close();
        cn.close();

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
                this,
                "Error al conectar con la base de datos.\n" + e.getMessage()
        );

    }

}

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Login().setVisible(true);
        });
    }
}