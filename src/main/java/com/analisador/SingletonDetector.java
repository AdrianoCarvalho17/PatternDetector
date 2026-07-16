// ==========================================
// Arquivo: SingletonDetector.java
// Código para detectar se o padrão de projeto escolido dentro da pasta teste, 
// selecionado pelo usuário, pertence ao Singleton
// ==========================================

package com.analisador;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.ConstructorDeclaration;
import com.github.javaparser.ast.body.FieldDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;

public class SingletonDetector extends VoidVisitorAdapter<Void> implements IPatternDetector {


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

        boolean hasConstructors = !n.getConstructors().isEmpty();
        boolean allConstructorsPrivate = true;

        for (ConstructorDeclaration cd : n.getConstructors()) {
            if (!cd.isPrivate()) {
                allConstructorsPrivate = false;
                break;
            }
        }

        if (!hasConstructors || !allConstructorsPrivate) {
            return; 
        }

        boolean hasStaticSelfField = false;
        for (FieldDeclaration fd : n.getFields()) {
            if (fd.isStatic() && fd.isPrivate() && fd.getElementType().asString().equals(className)) {
                hasStaticSelfField = true;
                break;
            }
        }

        boolean hasStaticAccessMethod = false;
        String methodName = "";
        for (MethodDeclaration md : n.getMethods()) {
            if (md.isStatic() && md.isPublic() && md.getType().asString().equals(className)) {
                hasStaticAccessMethod = true;
                methodName = md.getNameAsString();
                break;
            }
        }

        if (hasStaticSelfField && hasStaticAccessMethod) {
            printOutput(className, methodName);
        }
    }

    private void printOutput(String className, String methodName) {
        System.out.println("[PADRÃO DETECTADO] Singleton");
        System.out.println("Elementos identificados: Classe \"" + className + 
                           "\" possui construtor privado, atributo estático do próprio tipo e método de acesso \"" + 
                           methodName + "()\".");
        
        System.out.println("Vantagem neste contexto: Garante que haverá apenas uma única instância da classe \"" + 
                           className + "\" em toda a aplicação, centralizando o acesso global através do método \"" + 
                           methodName + "()\".");
        System.out.println("Risco/desvantagem neste contexto: Introduz um estado global na aplicação, o que pode dificultar testes unitários devido ao forte acoplamento com a classe \"" + 
                           className + "\".\n");
    }
}