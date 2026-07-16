// ==========================================
// Arquivo: Calculadora.java
// Exemplo de código comum, sem nenhum padrão estrutural retirado de exercícios anteriores
// ==========================================

package com.analisador.exemplos;


public class Calculadora {
    

    private double ultimoResultado;


    public Calculadora() {
        this.ultimoResultado = 0.0;
    }


    public double somar(double a, double b) {
        this.ultimoResultado = a + b;
        return this.ultimoResultado;
    }

    public double subtrair(double a, double b) {
        this.ultimoResultado = a - b;
        return this.ultimoResultado;
    }

    public double getUltimoResultado() {
        return this.ultimoResultado;
    }
}