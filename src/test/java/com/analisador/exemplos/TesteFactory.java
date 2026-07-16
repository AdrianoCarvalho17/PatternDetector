// ==========================================
// Arquivo: TesteFactory.java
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

// ==========================================
// CASO 1: O VERDADEIRO FACTORY METHOD (Deve ser detectado)
// ==========================================
class CriadorDeRelatorio {
    
    // Promete retornar 'Documento', mas dá new em 'RelatorioFinanceiro'. (Tipos diferentes = Polimorfismo)
    public Documento fabricarDocumento() {
        return new RelatorioFinanceiro();
    }
}

// ==========================================
// CASO 2: ARMADILHA 1 - INSTANCIAÇÃO SIMPLES (NÃO deve ser detectado)
// ==========================================
class CriadorDeFatura {
    
    // Promete retornar 'Fatura' e dá new na exata mesma classe 'Fatura'. Não há uso de interface.
    public Fatura fabricarFatura() {
        return new Fatura();
    }
}

// ==========================================
// CASO 3: ARMADILHA 2 - STATIC FACTORY (NÃO deve ser detectado)
// ==========================================
class FabricaEstatica {
    
    // É estático. O padrão Factory Method original depende de herança e métodos de instância (não-estáticos).
    public static Documento criarEstatico() {
        return new RelatorioFinanceiro();
    }
}