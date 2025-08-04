/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Instrucciones;

import Arbol.TablaSimbolos;
import Interfaces.Instruccion;
import java.util.Set;

/**
 *
 * @author danie
 */
public class EvaluarElementos implements Instruccion {
    private final Set<Character> elementosParaEvaluar;
    private final String nombreOperacion;

    public EvaluarElementos(Set<Character> elementosParaEvaluar, String nombreOperacion) {
        this.elementosParaEvaluar = elementosParaEvaluar;
        this.nombreOperacion = nombreOperacion;
    }

    @Override
    public void interpretar(TablaSimbolos tablaDeSimbolos) {
        Set<Character> elementosOperacion=tablaDeSimbolos.obtenerElementos(nombreOperacion);
        String cadena="==============================\n";
        cadena+="Evaluar "+nombreOperacion+"\n";
        cadena+="==============================\n";
        for(Character elemento:elementosParaEvaluar){
            if(elementosOperacion.contains(elemento)){
                System.out.println(String.valueOf(elemento)+"->exitoso");
                cadena+=String.valueOf(elemento)+"->exitoso\n";
            }else{
                System.out.println(String.valueOf(elemento)+"->fallo");
                cadena+=String.valueOf(elemento)+"->fallo\n";
            }
        }
        tablaDeSimbolos.crearCadenaConsola(cadena);
    }
    
}
