// ==========================================
// Arquivo: PatternDetector.java
// Código para de interface java destinado a servir de base
// para os detectors (Singleton, Flyweight, Factory)
// ==========================================

package com.analisador;

import com.github.javaparser.ast.CompilationUnit;

public interface IPatternDetector {
    boolean detect(CompilationUnit cu); 
}