// ==========================================
// Arquivo: FlyweightDetector.java
// Código para detectar se o padrão de projeto escolido dentro da pasta teste, 
// selecionado pelo usuário, pertence ao Flyweight
// ==========================================

package com.analisador;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.FieldDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.expr.ObjectCreationExpr;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;

import java.util.List;

public class FlyweightDetector extends VoidVisitorAdapter<Void> implements IPatternDetector {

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


        if (n.isInterface()) return;

        String className = n.getNameAsString();

        boolean hasMapCache = false;
        String mapFieldName = "";
        
        for (FieldDeclaration fd : n.getFields()) {
            String fieldType = fd.getElementType().asString();

            if (fieldType.contains("Map")) { 
                hasMapCache = true;
                mapFieldName = fd.getVariables().get(0).getNameAsString();
                break;
            }
        }


        if (!hasMapCache) return;


        for (MethodDeclaration md : n.getMethods()) {

            if (md.getType().isVoidType()) continue;

            String returnType = md.getType().asString();
            String methodName = md.getNameAsString();


            List<ObjectCreationExpr> instantiations = md.findAll(ObjectCreationExpr.class);
            if (instantiations.isEmpty()) continue;


            List<MethodCallExpr> mapCalls = md.findAll(MethodCallExpr.class);
            boolean usesMap = false;
            
            for (MethodCallExpr call : mapCalls) {

                if (call.getScope().isPresent() && call.getScope().get().toString().equals(mapFieldName)) {
                    usesMap = true;
                    break;
                }
            }

            if (usesMap) {
                printOutput(className, methodName, mapFieldName, returnType);
                return;
            }
        }
    }

    private void printOutput(String className, String methodName, String mapFieldName, String returnType) {
        System.out.println("[PADRÃO DETECTADO] Flyweight");
        System.out.println("Elementos identificados: A classe \"" + className + 
                           "\" atua como uma fábrica (Flyweight Factory), utilizando a estrutura de dados \"" + mapFieldName + 
                           "\" (Map) como cache para armazenar e reaproveitar instâncias do tipo \"" + returnType + 
                           "\" no método \"" + methodName + "()\".");
        
        
        System.out.println("Vantagem neste contexto: Reduz drasticamente o consumo de memória ao evitar a criação repetida de objetos \"" + 
                           returnType + "\" com o mesmo estado, reaproveitando as instâncias salvas em \"" + mapFieldName + "\".");
        
        
        System.out.println("Risco/desvantagem neste contexto: Aumenta a complexidade do código e pode causar problemas de concorrência (thread-safety) se múltiplos fluxos tentarem acessar e modificar o cache \"" + 
                           mapFieldName + "\" simultaneamente dentro de \"" + methodName + "()\" sem o devido sincronismo.\n");
    }
}
