package com.colecciones;

import java.util.Comparator;

public class ComparadorNombre implements Comparator<Empleado>{
    public int compare(Empleado a, Empleado b){
        return a.nombre.compareTo(b.nombre);
    }
}
