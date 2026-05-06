package com.colecciones;

public class Empleado implements Comparable<Empleado>{
    String nombre;
    int edad;

    public Empleado(String n,int e){
        nombre=n; edad=e;
    }

    public int compareTo(Empleado o){
        return this.edad - o.edad;
    }

    public String toString(){
        return nombre+"("+edad+")";
    }
}
