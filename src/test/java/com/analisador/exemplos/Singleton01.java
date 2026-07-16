// ==========================================
// Arquivo: Singleton01.java
// Código para teste adptado e retirado do material do Professor Ricardo
// ==========================================

package com.analisador.exemplos;

public class Singleton01 {

    private static Singleton01 instancia = new Singleton01();
    private Singleton01() {
    }

    public static Singleton01 getInstancia() {
        return instancia;
    }

    public void log(String mensagem) {
        System.out.println("[LOG] " + mensagem);
    }
}
