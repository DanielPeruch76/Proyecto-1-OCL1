/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Instrucciones;

import Arbol.TablaSimbolos;
import Interfaces.Instruccion;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 * @author danie
 */
public class AgregarConjuntoNotacion2 implements Instruccion {
    private final String nombreConjunto;
    private final String primero;
    private final String ultimo;

    public AgregarConjuntoNotacion2(String nombreConjunto, String primero, String ultimo) {
        this.nombreConjunto = nombreConjunto;
        this.primero = primero;
        this.ultimo = ultimo;
    }

    @Override
    public void interpretar(TablaSimbolos tablaDeSimbolos) {
        List<Character> conjuntoUniverso = new ArrayList<>();
        Set<Character> elementos=new HashSet<>();
        int indice = 33;
        
        do {
            conjuntoUniverso.add((char)indice);
            indice++;
        } while (indice <= 126);
        
        char valorIzquierdo=primero.charAt(0);
        char valorDerecho=ultimo.charAt(0);
        int rangoIzquierdo=conjuntoUniverso.indexOf(valorIzquierdo);
        int rangoDerecho=conjuntoUniverso.indexOf(valorDerecho);
        
        if(rangoIzquierdo<=rangoDerecho){
            for(int i=rangoIzquierdo;i<=rangoDerecho;i++){
                elementos.add(conjuntoUniverso.get(i));
            }
        }else if(rangoIzquierdo>rangoDerecho){
            for(int i=rangoIzquierdo;i<conjuntoUniverso.size();i++){
                elementos.add(conjuntoUniverso.get(i));
            }
            for(int i=0;i<=rangoDerecho;i++){
                elementos.add(conjuntoUniverso.get(i));
            }
        }
        tablaDeSimbolos.agregarConjunto(nombreConjunto, elementos);
        System.out.println("Conjunto: " + nombreConjunto + ", definido con los elementos: " + elementos);
        
      
    }
    
}
