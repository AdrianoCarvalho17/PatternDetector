// ==========================================
// Arquivo: Logger.java
// Código para teste adptado e retirado do material do Professor Ricardo
// ==========================================

package com.analisador.exemplos;

public class Logger {

    private static Logger instancia = new Logger();
    private Logger() {
    }

    public static Logger getInstancia() {
        return instancia;
    }

    public void log(String mensagem) {
        System.out.println("[LOG] " + mensagem);
    }
}
