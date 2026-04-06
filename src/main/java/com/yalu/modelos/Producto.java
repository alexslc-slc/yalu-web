package com.yalu.modelos;

import com.google.gson.annotations.SerializedName;

public class Producto {
    private int id;
    private String nombre;
    private String descripcion;

    @SerializedName("precio_base")
    private double precioBase;

    @SerializedName("categoria_nombre")
    private String categoriaNombre;

    @SerializedName("marca_nombre")
    private String marcaNombre;

    @SerializedName("imagen_principal")
    private String imagenPrincipal;

    @SerializedName("tiene_stock")
    private boolean tieneStock;

    public int getId()                  { return id; }
    public String getNombre()           { return nombre; }
    public String getDescripcion()      { return descripcion; }
    public double getPrecioBase()       { return precioBase; }
    public String getCategoria()        { return categoriaNombre; }
    public String getMarca()            { return marcaNombre; }
    public String getImagenPrincipal()  { return imagenPrincipal; }
    public boolean isTieneStock()       { return tieneStock; }
}