package com.example.prueba_jose_aravena;

public class Tarea_name {
    private String nombre;
    private String categoria;
    private String prioridad;
    private String estado;

    public Tarea_name(String nombre, String categoria, String prioridad, String estado) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.prioridad = prioridad;
        this.estado = estado;
    }

    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public String getPrioridad() { return prioridad; }
    public String getEstado() { return estado; }
}
