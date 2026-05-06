package com.ejercicios;
public class Reporte {
    public void generarEncabezado() { System.out.println("=== REPORTE ==="); }
    public String obtenerCuerpo() { return "Contenido del reporte"; }
    public void agregarSecciones(String... s) {
        for (String sec : s) System.out.println(sec);
    }
}