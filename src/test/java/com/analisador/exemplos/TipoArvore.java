// ==========================================
// Arquivo: TipoArvore.java
// Código para teste adaptado e retirado do material de apresentação
// do seminário sobre o padrão de projeto Flyweight
// ==========================================

package com.analisador.exemplos;

import java.util.HashMap;
import java.util.Map;

public class TipoArvore {
    private String tipo;
    private String textura;
    private String modelo3D;
    
    public TipoArvore(String tipo, String textura, String modelo3D){
        this.tipo = tipo;
        this.textura = textura;
        this.modelo3D = modelo3D;
    }
}

class Arvore {
    private int x;
    private int y;
    
    private TipoArvore tipo;

    public Arvore(int x, int y, TipoArvore tipo) {
        this.x = x;
        this.y = y;
        this.tipo = tipo;
    }
}

class FabricaArvore {
    // A estrutura de Cache/Pool que o nosso detector vai encontrar
    private static Map<String, TipoArvore> tipos = new HashMap<>();

    public static TipoArvore getTipo(String tipo) {
        // A interação com o Map
        if (!tipos.containsKey(tipo)) {
            // A instanciação ('new') dentro do método
            tipos.put(tipo,
                new TipoArvore(
                    tipo,
                    tipo + ".png",
                    tipo + ".obj"
                )
            );
        }
        return tipos.get(tipo);
    }
}