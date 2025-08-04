/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arbol;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author danie
 */
public class TablaSimbolos {
    private Map<String, Set<Character>> tablaDeSimbolos;
    private String cadenaResultado;
    
    public TablaSimbolos(){
        this.tablaDeSimbolos = new HashMap<>();
        this.cadenaResultado="";
    }
    
    public void agregarConjunto(String name, Set<Character> elements){
        this.tablaDeSimbolos.put(name, elements);
    }
    
    public Set<Character> obtenerElementos(String name){
        return this.tablaDeSimbolos.get(name);
    }
    
    public boolean contieneConjunto(String name){
        return this.tablaDeSimbolos.containsKey(name);
    }
    
    public void crearCadenaConsola(String valor){
        this.cadenaResultado+=valor+"\n";
    }

    public String getCadenaResultado() {
        return cadenaResultado;
    }
    
}
