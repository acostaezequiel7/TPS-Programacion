package com.ejercicios;
public class CuentaBancaria {
    private double saldo;
    public void depositar(double monto) {
        if (monto > 0) saldo += monto;
        else System.out.println("Monto inválido");
    }
    public double getSaldo() { return saldo; }
}