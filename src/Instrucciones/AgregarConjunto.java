/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Instrucciones;

import Arbol.TablaSimbolos;
import java.util.Set;
import Interfaces.Instruccion;

/**
 *
 * @author danie
 */
public class AgregarConjunto implements Instruccion {
    private final String nombreConjunto;
    private final Set<Character> elementos;

    public AgregarConjunto(String nombreConjunto, Set<Character> elementos) {
        this.nombreConjunto = nombreConjunto;
        this.elementos = elementos;
    }
    
    @Override
    public void interpretar(TablaSimbolos tablaDeSimbolos) {
        tablaDeSimbolos.agregarConjunto(nombreConjunto, elementos);
        System.out.println("Conjunto: " + nombreConjunto + ", definido con los elementos: " + elementos);
    }
}
