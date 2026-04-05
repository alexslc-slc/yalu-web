package com.yalu.modelos;

public class Producto {
    private int id;
    private String nombre;
    private String descripcion;
    private double precio_base;
    private String categoria_nombre;
    private String marca_nombre;
    private String imagen_principal;
    private boolean tiene_stock;

    // Getters
    public int getId()               { return id; }
    public String getNombre()        { return nombre; }
    public String getDescripcion()   { return descripcion; }
    public double getPrecioBase()    { return precio_base; }
    public String getCategoria()     { return categoria_nombre; }
    public String getMarca()         { return marca_nombre; }
    public String getImagen()        { return imagen_principal; }
    public boolean isTieneStock()    { return tiene_stock; }
}