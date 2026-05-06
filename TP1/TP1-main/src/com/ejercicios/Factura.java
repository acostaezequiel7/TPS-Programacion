package com.ejercicios;
public class Factura extends Documento implements Exportable, Auditable {
    public void procesar() { System.out.println("Procesando factura..."); }
    public void procesar(boolean urgente) {
        if (urgente) System.out.println("Factura urgente...");
    }
    public void exportar() { System.out.println("Exportando factura"); }
    public void registrarAuditoria() { System.out.println("Auditando factura"); }
}