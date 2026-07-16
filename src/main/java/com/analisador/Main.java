// ==========================================
// Arquivo: Main.java
// Código principal para executar todo o programa
// ==========================================

package com.analisador;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args){

        // Caminho mantido exatamente como você pediu
        File pastaTestes = new File("project01/src/test/java/com/analisador/exemplos");

        if (!pastaTestes.exists() || !pastaTestes.isDirectory()) {
            System.err.println("Erro: A pasta de testes não foi encontrada no caminho: " + pastaTestes.getAbsolutePath());
            return;
        }

        File[] arquivos = pastaTestes.listFiles((dir, nome) -> nome.endsWith(".java"));

        if (arquivos == null || arquivos.length == 0) {
            System.out.println("Nenhum arquivo .java foi encontrado dentro da pasta de testes.");
            return;
        }

        System.out.println("=== ANALISADOR DE PADRÕES DE PROJETO ===");
        System.out.println("Arquivos disponíveis para análise:");
        
        for (int i = 0; i < arquivos.length; i++) {
            System.out.println("[" + (i + 1) + "] " + arquivos[i].getName());
        }

        System.out.print("\nDigite o número do arquivo que deseja analisar: ");
        
        Scanner scanner = new Scanner(System.in);
        int escolha = -1;
        
        try {
            escolha = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.err.println("Erro: Você não digitou um número válido.");
            scanner.close();
            return;
        }
        
        scanner.close();

        if (escolha < 1 || escolha > arquivos.length) {
            System.err.println("Erro: Escolha inválida. O número deve estar entre 1 e " + arquivos.length);
            return;
        }

        File archiveProjeto = arquivos[escolha - 1];

        System.out.println("\n--------------------------------------------------");
        System.out.println("Analisando o arquivo: " + archiveProjeto.getName() + "...\n");
        
        try {
            CompilationUnit arvoreSintatica = StaticJavaParser.parse(archiveProjeto);

            // CORREÇÃO AQUI: Mudado de IPatternDetector para PatternDetector
            List<IPatternDetector> detectores = new ArrayList<>();
            detectores.add(new SingletonDetector());
            detectores.add(new FlyweightDetector());
            detectores.add(new FactoryMethodDetector());

            // Variável para rastrear se pelo menos UM detector achou algo
            boolean encontrouAlgumPadrao = false;

            // Executa cada detector na árvore sintática
            for (IPatternDetector detector : detectores) {
                boolean achouNesteDetector = detector.detect(arvoreSintatica);
                if (achouNesteDetector) {
                    encontrouAlgumPadrao = true;
                }
            }

            // Cumprindo a exigência do PDF caso o código não tenha padrões
            if (!encontrouAlgumPadrao) {
                System.out.println("Nenhum padrão de projeto foi detectado no código analisado[cite: 29].");
            }

        } catch (FileNotFoundException e) {
            System.err.println("Erro: Arquivo não encontrado - " + archiveProjeto.getAbsolutePath());
        } catch (Exception e){
            System.err.println("Erro: Arquivo não processado: " + e.getMessage());
        }
        
        System.out.println("--------------------------------------------------");
    }
}