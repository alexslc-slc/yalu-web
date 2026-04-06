package com.yalu.modelos;

public class Variante {
    private int id;
    private String nombre_variante;
    private double precio;
    private int stock;
    private boolean activo;

    public int getId()             { return id; }
    public String getNombre()      { return nombre_variante; }
    public double getPrecio()      { return precio; }
    public int getStock()          { return stock; }
    public boolean isActivo()      { return activo; }
}