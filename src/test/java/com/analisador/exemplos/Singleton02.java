// ==========================================
// Arquivo: Singleton02.java
// Código para teste retirado do site refactoring.guru sobre 
// padrão de projeto singleton
// ==========================================

package com.analisador.exemplos;

public final class Singleton02 {

    private static volatile Singleton02 instance;

    public String value;

    private Singleton02(String value) {
        this.value = value;
    }

    public static Singleton02 getInstance(String value) {

        Singleton02 result = instance;
        if (result != null) {
            return result;
        }
        synchronized(Singleton02.class) {
            if (instance == null) {
                instance = new Singleton02(value);
            }
            return instance;
        }
    }
}