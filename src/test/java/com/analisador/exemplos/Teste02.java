// ==========================================
// Arquivo: Teste02.java
// Código para teste retirado do site refactoring.guru sobre 
// padrão de projeto singleton
// ==========================================

package com.analisador.exemplos;

public final class Teste02 {

    private static volatile Teste02 instance;

    public String value;

    private Teste02(String value) {
        this.value = value;
    }

    public static Teste02 getInstance(String value) {

        Teste02 result = instance;
        if (result != null) {
            return result;
        }
        synchronized(Teste02.class) {
            if (instance == null) {
                instance = new Teste02(value);
            }
            return instance;
        }
    }
}