// ==========================================
// Arquivo: Teste03.java
// Código para teste gerado por IA (gemini)
// ==========================================

package com.analisador.exemplos;

interface Documento {
    void imprimir();
}

class RelatorioFinanceiro implements Documento {
    public void imprimir() {
        System.out.println("Imprimindo relatório...");
    }
}

class Fatura {
    public void cobrar() {
        System.out.println("Cobrando fatura...");
    }
}


class CriadorDeRelatorio {
    
    public Documento fabricarDocumento() {
        return new RelatorioFinanceiro();
    }
}


class CriadorDeFatura {
    
    public Fatura fabricarFatura() {
        return new Fatura();
    }
}


class FabricaEstatica {
    
    public static Documento criarEstatico() {
        return new RelatorioFinanceiro();
    }
}