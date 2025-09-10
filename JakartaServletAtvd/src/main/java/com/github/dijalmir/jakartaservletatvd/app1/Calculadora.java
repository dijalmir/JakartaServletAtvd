package com.github.dijalmir.jakartaservletatvd.app1;

public class Calculadora {
    public double somar(double a, double b) { return a + b; }
    public double subtrair(double a, double b) { return a - b; }
    public double multiplicar(double a, double b) { return a * b; }
    public Double dividir(double a, double b) {
        if (b == 0) {
            return null; // Tratamento para divisão por zero
        }
        return a / b;
    }
}