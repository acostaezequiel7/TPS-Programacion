package com.colecciones;

import java.util.*;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n=== MENÚ COLECCIONES ===");
            System.out.println("1 - Arrays");
            System.out.println("2 - ArrayList");
            System.out.println("3 - Set");
            System.out.println("4 - Map");
            System.out.println("5 - Ordenamiento");
            System.out.println("0 - Salir");
            op = sc.nextInt();

            switch(op){
                case 1: usarArray(); break;
                case 2: usarLista(); break;
                case 3: usarSet(); break;
                case 4: usarMap(); break;
                case 5: ordenar(); break;
            }

        } while(op != 0);

        sc.close();
    }

    static void usarArray(){
        int[] arr = new int[5];
        for(int i=0;i<5;i++) arr[i]=i+1;
        arr[2]=99;
        System.out.println("Último: "+arr[arr.length-1]);

        String[] nombres={"Juan","Ana","Pedro"};
        Arrays.sort(nombres);
        System.out.println(Arrays.toString(nombres));
        System.out.println("Buscar Ana: "+Arrays.binarySearch(nombres,"Ana"));
    }

    static void usarLista(){
        ArrayList<String> lista = new ArrayList<>();
        lista.add("A"); lista.add("B"); lista.add("C");
        lista.set(1,"X");
        System.out.println(lista.get(0));
        lista.remove(2);
        System.out.println(lista);
    }

    static void usarSet(){
        Set<Integer> set = new HashSet<>();
        set.add(1); set.add(1); set.add(1);
        System.out.println("Tamaño: "+set.size());
        System.out.println(set.contains(1));
        set.remove(1);
        System.out.println(set);
    }

    static void usarMap(){
        Map<Integer,String> map = new HashMap<>();
        map.put(1,"Juan");
        map.put(2,"Ana");
        System.out.println(map.get(1));
        map.replace(1,"Pedro");
        map.remove(2);
        System.out.println(map);

        TreeMap<Integer,String> tree = new TreeMap<>(map);
        for(Integer k: tree.keySet()){
            System.out.println(k+" -> "+tree.get(k));
        }
    }

    static void ordenar(){
        List<Empleado> lista = new ArrayList<>();
        lista.add(new Empleado("Juan",30));
        lista.add(new Empleado("Ana",25));

        Collections.sort(lista);
        System.out.println("Por edad: "+lista);

        Collections.sort(lista,new ComparadorNombre());
        System.out.println("Por nombre: "+lista);
    }
}
