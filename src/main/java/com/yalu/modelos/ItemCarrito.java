package com.yalu.modelos;

public class ItemCarrito {
    private int productoId;
    private int varianteId;
    private String nombre;
    private double precio;
    private int cantidad;

    public ItemCarrito(int productoId, int varianteId, 
                       String nombre, double precio, int cantidad) {
        this.productoId = productoId;
        this.varianteId = varianteId;
        this.nombre     = nombre;
        this.precio     = precio;
        this.cantidad   = cantidad;
    }

    public int getProductoId()  { return productoId; }
    public int getVarianteId()  { return varianteId; }
    public String getNombre()   { return nombre; }
    public double getPrecio()   { return precio; }
    public int getCantidad()    { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public double getSubtotal() { return precio * cantidad; }
}