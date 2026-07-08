package com.mycompany.modelo;

public class Producto {

    private int idProducto;
    private String nombre;
    private String categoria;
    private double precio;
    private String disponible;
    private String estado;

    public Producto() {
    }

    public Producto(int idProducto, String nombre, String categoria,
                    double precio, int stock, String estado) {

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.disponible = disponible;
        this.estado = estado;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getDisponible() {
    return disponible;
}

    public void setDisponible(String disponible) {
    this.disponible = disponible;
}

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

}