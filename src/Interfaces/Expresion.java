/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import java.util.Set;
import Arbol.TablaSimbolos;
import java.util.ArrayList;

/**
 *
 * @author danie
 */
public interface Expresion {
    Set<Character> evaluar(TablaSimbolos tablaSimbolos);
    String simplificar(Expresion operacion);
    String simplificarConjunto(Expresion operacion,ArrayList<String> lista);
}
