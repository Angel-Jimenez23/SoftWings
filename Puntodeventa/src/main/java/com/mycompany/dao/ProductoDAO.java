package com.mycompany.dao;

import com.mycompany.conexion.Conexion;
import com.mycompany.modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {


    public boolean agregarProducto(Producto producto) {

        String sql = "INSERT INTO productos(nombre, categoria, precio, disponible, estado) VALUES (?, ?, ?, ?, ?)";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getCategoria());
            ps.setDouble(3, producto.getPrecio());
            ps.setString(4, producto.getDisponible());
            ps.setString(5, producto.getEstado());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    
    public List<Producto> listarProductos() {

        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM productos ORDER BY id_producto";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Producto p = new Producto();

                p.setIdProducto(rs.getInt("id_producto"));
                p.setNombre(rs.getString("nombre"));
                p.setCategoria(rs.getString("categoria"));
                p.setPrecio(rs.getDouble("precio"));
                p.setDisponible(rs.getString("Disponible"));
                p.setEstado(rs.getString("estado"));

                lista.add(p);

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    
    public List<Producto> buscarProducto(String nombre) {

        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM productos WHERE nombre LIKE ?";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, "%" + nombre + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Producto p = new Producto();

                p.setIdProducto(rs.getInt("id_producto"));
                p.setNombre(rs.getString("nombre"));
                p.setCategoria(rs.getString("categoria"));
                p.setPrecio(rs.getDouble("precio"));
                p.setDisponible(rs.getString("Disponible"));
                p.setEstado(rs.getString("estado"));

                lista.add(p);

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    
    public boolean actualizarProducto(Producto producto) {

        String sql = "UPDATE productos SET nombre=?, categoria=?, precio=?, disponible=?, estado=? WHERE id_producto=?";

        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getCategoria());
            ps.setDouble(3, producto.getPrecio());
            ps.setString(4, producto.getDisponible());
            ps.setString(5, producto.getEstado());
            ps.setInt(6, producto.getIdProducto());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

    JOptionPane.showMessageDialog(
        null,
        e.getMessage()
    );

    e.printStackTrace();

    return false;

}

    }
    public boolean cambiarEstado(int idProducto, String estado){

    String sql = "UPDATE productos SET estado=? WHERE id_producto=?";

    try(Connection cn = Conexion.conectar();
        PreparedStatement ps = cn.prepareStatement(sql)){

        ps.setString(1, estado);
        ps.setInt(2, idProducto);

        return ps.executeUpdate() > 0;

    }catch(SQLException e){

        JOptionPane.showMessageDialog(null,
                e.getMessage());

    }

    return false;

}
    public List<Producto> listarProductosVenta() {

    List<Producto> lista = new ArrayList<>();

    String sql = """
            SELECT *
            FROM productos
            WHERE estado='Activo'
            AND disponible='Sí'
            ORDER BY nombre
            """;

    try (Connection cn = Conexion.conectar();
         PreparedStatement ps = cn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Producto p = new Producto();

            p.setIdProducto(rs.getInt("id_producto"));
            p.setNombre(rs.getString("nombre"));
            p.setCategoria(rs.getString("categoria"));
            p.setPrecio(rs.getDouble("precio"));
            p.setDisponible(rs.getString("disponible"));
            p.setEstado(rs.getString("estado"));

            lista.add(p);

        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(null, e.getMessage());

    }

    return lista;

}

}