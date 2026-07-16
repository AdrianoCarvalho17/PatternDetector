// ==========================================
// Arquivo: FactoryMethodDetector.java
// Código para detectar se o padrão de projeto escolido dentro da pasta teste, 
// selecionado pelo usuário, pertence ao Factory Method
// ==========================================


package com.analisador;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.ObjectCreationExpr;
import com.github.javaparser.ast.stmt.ReturnStmt;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;

import java.util.List;

public class FactoryMethodDetector extends VoidVisitorAdapter<Void> implements IPatternDetector {


    private boolean padraoEncontrado = false;

    @Override
    public boolean detect(CompilationUnit cu) {
        this.padraoEncontrado = false; 
        this.visit(cu, null);
        return this.padraoEncontrado;  
    }

    @Override
    public void visit(ClassOrInterfaceDeclaration n, Void arg) {
        super.visit(n, arg);

        // Ignoramos interfaces, pois estamos buscando a classe "Criador Concreto" que implementa o método
        if (n.isInterface()) return;

        String creatorName = n.getNameAsString();

        for (MethodDeclaration md : n.getMethods()) {
            // O Factory Method original depende de herança (override), logo, não é estático
            if (md.isStatic() || md.isPrivate()) continue;

            // O tipo de retorno precisa ser uma referência (Objeto/Interface), não primitivo (int, boolean) ou void
            if (md.getType().isPrimitiveType() || md.getType().isVoidType()) continue;

            String returnType = md.getType().asString(); // O tipo prometido na assinatura (Produto)

            // Buscamos todas as linhas de "return" dentro desse método
            List<ReturnStmt> returnStmts = md.findAll(ReturnStmt.class);
            for (ReturnStmt returnStmt : returnStmts) {
                
                // Verificamos se dentro do return existe a criação de um objeto (um 'new')
                List<ObjectCreationExpr> creations = returnStmt.findAll(ObjectCreationExpr.class);

                if (!creations.isEmpty()) {
                    // Pegamos o nome exato da classe que levou o 'new' (Produto Concreto)
                    String instantiatedType = creations.get(0).getType().asString();

                    // A MÁGICA: Se o método promete retornar 'X', mas dá new em 'Y', é um Factory Method!
                    // Exemplo: Promete retornar "Documento", mas dá return new "DocumentoPdf()".
                    if (!returnType.equals(instantiatedType) && !returnType.equals("Object")) {
                        printOutput(creatorName, md.getNameAsString(), returnType, instantiatedType);
                        return; // Achou o padrão, encerra a busca nesta classe
                    }
                }
            }
        }
    }

    private void printOutput(String creatorName, String methodName, String productName, String concreteProductName) {
        System.out.println("[PADRÃO DETECTADO] Factory Method");
        
        System.out.println("Elementos identificados: A classe \"" + creatorName + 
                           "\" possui o método \"" + methodName + 
                           "()\" que tem como assinatura de retorno o tipo genérico/base \"" + productName + 
                           "\", mas instancia estruturalmente a classe concreta \"" + concreteProductName + "\" via polimorfismo.");
        
        System.out.println("Vantagem neste contexto: Oculta a lógica de instanciação da classe \"" + 
                           concreteProductName + "\" de quem chama o método \"" + methodName + 
                           "()\", permitindo adicionar novos tipos de \"" + productName + "\" no futuro sem alterar o código cliente.");
        
        System.out.println("Risco/desvantagem neste contexto: Pode levar a uma proliferação de classes, caso seja necessário criar uma nova subclasse de \"" + 
                           creatorName + "\" apenas para retornar um tipo diferente de \"" + concreteProductName + "\".\n");
    }
}