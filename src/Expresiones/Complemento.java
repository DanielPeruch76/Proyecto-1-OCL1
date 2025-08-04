/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Expresiones;

import Arbol.TablaSimbolos;
import Interfaces.Expresion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author danie
 */
public class Complemento implements Expresion{
    final Expresion conjunto;

    public Complemento(Expresion conjunto) {
        this.conjunto = conjunto;
    }

    public Expresion getConjunto() {
        return conjunto;
    }
    
    @Override
    public Set<Character> evaluar(TablaSimbolos tablaSimbolos) {
        Set<Character> operacion = new HashSet<>(Arrays.asList(
                                                               '!', '"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', 
                                                               '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', ':', ';', '<', '=', '>', '?', 
                                                               '@', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 
                                                               'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '[', '\\', ']', '^', '_', 
                                                               '`', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 
                                                               'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '{', '|', '}', '~'
                                                              ));
        operacion.removeAll(conjunto.evaluar(tablaSimbolos));
        return operacion;
    }

    @Override
    public String simplificar(Expresion operacion) {
        if (operacion instanceof Union operacionUnion){
            if (operacionUnion.conjunto1 instanceof DevolverElementos conjuntoPrimero && operacionUnion.conjunto2 instanceof DevolverElementos conjuntoSegundo){
                if (conjuntoPrimero.nombreConjunto.equals(conjuntoSegundo.nombreConjunto)){
                    return "Ley de Idempotencia\n"+operacion.simplificar(operacionUnion.conjunto1)+"\n"+operacion.simplificar(operacionUnion.conjunto2)+"\n";
                }
            }          
        }
        
        if (operacion instanceof Complemento operacionComplemento){
            if(operacionComplemento.getConjunto() instanceof Complemento operacionDobleComplemento){
                return "Ley de Doble Complemento\n"+operacion.simplificar(operacionDobleComplemento.getConjunto())+"\n";
            }
        }        
        return "";
    
    }

    @Override
    public String simplificarConjunto(Expresion operacion,ArrayList<String> lista) {
       
        if (operacion instanceof Union operacionUnion){
            if (operacionUnion.conjunto1 instanceof DevolverElementos conjuntoPrimero && operacionUnion.conjunto2 instanceof DevolverElementos conjuntoSegundo){
            //Propiedad Idempotentes
                if (conjuntoPrimero.nombreConjunto.equals(conjuntoSegundo.nombreConjunto)){
                    System.out.println("Usando propiedades Idempotentes de la Union");
                    if(!lista.contains("Ley de Idempotencias")){
                        lista.add("Ley de Idempotencias");
                    }
                    return "{"+conjuntoPrimero.nombreConjunto+"}";
                }else{
                    System.out.println("Usando una union normal");
                    return "U{"+conjuntoPrimero.nombreConjunto+"}{"+conjuntoSegundo.nombreConjunto+"}";
                }
            //Propiedades Asociativas
            }else if(operacionUnion.conjunto1 instanceof Union conjuntoDividir && operacionUnion.conjunto2 instanceof DevolverElementos conjuntoDerecho){
                if (conjuntoDividir.conjunto1 instanceof DevolverElementos conjuntoPrimero && conjuntoDividir.conjunto2 instanceof DevolverElementos conjuntoSegundo){
                    System.out.println("Si esta usando la propiedad Asociativa simple");
                    if(!lista.contains("Propiedad Asociativa")){
                        lista.add("Propiedad Asociativa");
                    }
                    return "UU{"+conjuntoDerecho.nombreConjunto+"}{"+conjuntoPrimero.nombreConjunto+"}{"+conjuntoSegundo.nombreConjunto+"}";
                }else{
                    System.out.println("Si esta usando la propiedad Asociativa con funciones else");
                    if(!lista.contains("Propiedad Asociativa")){
                        lista.add("Propiedad Asociativa");
                    }
                    return "UU{"+conjuntoDerecho.nombreConjunto+"}"+operacion.simplificarConjunto(conjuntoDividir.conjunto1,lista)+operacion.simplificarConjunto(conjuntoDividir.conjunto2,lista);
                }
            }else if(operacionUnion.conjunto1 instanceof Union conjuntoDividir){
                if (conjuntoDividir.conjunto1 instanceof DevolverElementos conjuntoPrimero && conjuntoDividir.conjunto2 instanceof DevolverElementos conjuntoSegundo){
                    System.out.println("Se esta usando la propiedad Asociativa con llamada de función de la primera unión");
                    if(!lista.contains("Propiedad Asociativa")){
                        lista.add("Propiedad Asociativa");
                    }
                    return "UU"+operacion.simplificarConjunto(operacionUnion.conjunto2,lista)+"{"+conjuntoPrimero.nombreConjunto+"}{"+conjuntoSegundo.nombreConjunto+"}";
                }else{
                    System.out.println("Se esta usando la propiedad Asociativa en Unión con todas las llamadas de función");
                    if(!lista.contains("Propiedad Asociativa")){
                        lista.add("Propiedad Asociativa");
                    }
                    return "UU"+operacion.simplificarConjunto(operacionUnion.conjunto2,lista)+operacion.simplificarConjunto(conjuntoDividir.conjunto1,lista)+operacion.simplificarConjunto(conjuntoDividir.conjunto2,lista);
                }
            
            //Propiedades Distributivas
            }else if(operacionUnion.conjunto1 instanceof Interseccion interseccionIzquierda && operacionUnion.conjunto2 instanceof Interseccion interseccionDerecha){
                if(interseccionIzquierda.getConjunto1() instanceof DevolverElementos operacionA1 && interseccionIzquierda.getConjunto2() instanceof DevolverElementos operacionA2 && interseccionDerecha.getConjunto1() instanceof DevolverElementos operacionB1 && interseccionDerecha.getConjunto2() instanceof DevolverElementos operacionB2){
                    if (operacionA1.nombreConjunto.equals(operacionB1.nombreConjunto)){
                        System.out.println("Se esta usando las propiedades distributivas de la union normales");
                        if(!lista.contains("Propiedad Distributiva")){
                            lista.add("Propiedad Distributiva");
                        }
                        return "&U{"+operacionA2.nombreConjunto+"}"+"{"+operacionB2.nombreConjunto+"}"+"{"+operacionA1.nombreConjunto+"}";
                    }
                }else if(interseccionIzquierda.getConjunto1() instanceof DevolverElementos operacionA1 && interseccionDerecha.getConjunto1() instanceof DevolverElementos operacionB1){
                    if (operacionA1.nombreConjunto.equals(operacionB1.nombreConjunto)){
                        System.out.println("Se esta usando las propiedades distributivas de la union con llamada de funciones");
                        if(!lista.contains("Propiedad Distributiva")){
                            lista.add("Propiedad Distributiva");
                        }
                        return "&U"+operacion.simplificarConjunto(interseccionIzquierda.getConjunto2(),lista)+operacion.simplificarConjunto(interseccionDerecha.getConjunto2(),lista)+"{"+operacionA1.nombreConjunto+"}";
                    }
                }
                //Propiedades Absorbentes
            }else if(operacionUnion.conjunto1 instanceof DevolverElementos operacionInicio && operacionUnion.conjunto2 instanceof Interseccion conjuntoDividir){
                if (conjuntoDividir.getConjunto1() instanceof DevolverElementos conjuntoPrimero){
                    if (operacionInicio.nombreConjunto.equals(conjuntoPrimero.nombreConjunto)){
                        System.out.println("Usando propiedad absorbente de la union");
                        if(!lista.contains("Propiedad Absorbente")){
                            lista.add("Propiedad Absorbente");
                        }
                        return "{"+operacionInicio.nombreConjunto+"}";
                    }
                }
            }else{
                System.out.println("Se uso el else en unión");
                return "U"+operacion.simplificarConjunto(operacionUnion.conjunto1,lista)+operacion.simplificarConjunto(operacionUnion.conjunto2,lista);
            }          
        }
        
        if (operacion instanceof Interseccion operacionInterseccion){
            if (operacionInterseccion.getConjunto1() instanceof DevolverElementos conjuntoPrimero && operacionInterseccion.getConjunto2() instanceof DevolverElementos conjuntoSegundo){
                // Propiedades Idempotentes
                if (conjuntoPrimero.nombreConjunto.equals(conjuntoSegundo.nombreConjunto)){
                    System.out.println("Usando propiedades Idempotentes de la Interseccion");
                    if(!lista.contains("Ley de Idempotencias")){
                        lista.add("Ley de Idempotencias");
                    }
                    return "{"+conjuntoPrimero.nombreConjunto+"}";
                }else{
                    System.out.println("Usando una intersección normal");
                    return "&{"+conjuntoPrimero.nombreConjunto+"}{"+conjuntoSegundo.nombreConjunto+"}";
                }
                //Propiedades Asociativas
            }else if(operacionInterseccion.getConjunto1() instanceof Interseccion conjuntoDividir && operacionInterseccion.getConjunto2() instanceof DevolverElementos conjuntoDerecho){
                if (conjuntoDividir.getConjunto1() instanceof DevolverElementos conjuntoPrimero && conjuntoDividir.getConjunto2() instanceof DevolverElementos conjuntoSegundo){
                    System.out.println("Si esta usando la propiedad Asociativa simple de la Interseccion");
                    if(!lista.contains("Propiedad Asociativa")){
                        lista.add("Propiedad Asociativa");
                    }
                    return "&&{"+conjuntoDerecho.nombreConjunto+"}{"+conjuntoPrimero.nombreConjunto+"}{"+conjuntoSegundo.nombreConjunto+"}";
                }else{
                    System.out.println("Si esta usando la propiedad Asociativa con funciones else");
                    if(!lista.contains("Propiedad Asociativa")){
                        lista.add("Propiedad Asociativa");
                    }
                    return "&&{"+conjuntoDerecho.nombreConjunto+"}"+operacion.simplificarConjunto(conjuntoDividir.getConjunto1(),lista)+operacion.simplificarConjunto(conjuntoDividir.getConjunto2(),lista);
                }
            }else if(operacionInterseccion.getConjunto1() instanceof Interseccion conjuntoDividir){
                if (conjuntoDividir.getConjunto1() instanceof DevolverElementos conjuntoPrimero && conjuntoDividir.getConjunto2() instanceof DevolverElementos conjuntoSegundo){
                    System.out.println("Se esta usando la propiedad Asociativa con llamada de función de la primera intersección");
                    if(!lista.contains("Propiedad Asociativa")){
                        lista.add("Propiedad Asociativa");
                    }
                    return "&&"+operacion.simplificarConjunto(operacionInterseccion.getConjunto2(),lista)+"{"+conjuntoPrimero.nombreConjunto+"}{"+conjuntoSegundo.nombreConjunto+"}";
                }else{
                    System.out.println("Se esta usando la propiedad Asociativa en intersección con todas las llamadas de función");
                    if(!lista.contains("Propiedad Asociativa")){
                        lista.add("Propiedad Asociativa");
                    }
                    return "&&"+operacion.simplificarConjunto(operacionInterseccion.getConjunto2(),lista)+operacion.simplificarConjunto(conjuntoDividir.getConjunto1(),lista)+operacion.simplificarConjunto(conjuntoDividir.getConjunto2(),lista);
                }
            //Propiedades Distributivas
            }else if(operacionInterseccion.getConjunto1() instanceof Union unionIzquierda && operacionInterseccion.getConjunto2() instanceof Union unionDerecha){
                if(unionIzquierda.conjunto1 instanceof DevolverElementos operacionA1 && unionIzquierda.conjunto2 instanceof DevolverElementos operacionA2 && unionDerecha.conjunto1 instanceof DevolverElementos operacionB1 && unionDerecha.conjunto2 instanceof DevolverElementos operacionB2){
                    if (operacionA1.nombreConjunto.equals(operacionB1.nombreConjunto)){
                        System.out.println("Se esta usando las propiedades distributivas de la intersección normales");
                        if(!lista.contains("Propiedad Distributiva")){
                            lista.add("Propiedad Distributiva");
                        }
                        return "U&{"+operacionA2.nombreConjunto+"}"+"{"+operacionB2.nombreConjunto+"}"+"{"+operacionA1.nombreConjunto+"}";
                    }
                }else if(unionIzquierda.conjunto1 instanceof DevolverElementos operacionA1 && unionDerecha.conjunto1 instanceof DevolverElementos operacionB1){
                    if (operacionA1.nombreConjunto.equals(operacionB1.nombreConjunto)){
                        System.out.println("Se esta usando las propiedades distributivas de la union con llamada de funciones");
                        if(!lista.contains("Propiedad Distributiva")){
                            lista.add("Propiedad Distributiva");
                        }
                        return "U&"+operacion.simplificarConjunto(unionIzquierda.conjunto2,lista)+operacion.simplificarConjunto(unionDerecha.conjunto2,lista)+"{"+operacionA1.nombreConjunto+"}";
                    }
                }
                //Propiedades Absorbentes
            }else if(operacionInterseccion.getConjunto1() instanceof DevolverElementos operacionInicio && operacionInterseccion.getConjunto2() instanceof Union conjuntoDividir){
                if (conjuntoDividir.conjunto1 instanceof DevolverElementos conjuntoPrimero){
                    if (operacionInicio.nombreConjunto.equals(conjuntoPrimero.nombreConjunto)){
                        System.out.println("Se usan propiedades absorbentes de la Intersección");
                        if(!lista.contains("Propiedad Absorbente")){
                            lista.add("Propiedad Absorbente");
                        }
                        return "{"+operacionInicio.nombreConjunto+"}";
                    }
                }
            }else{
                System.out.println("Se ejecuta el else en intersección");
                return "&"+operacion.simplificarConjunto(operacionInterseccion.getConjunto1(),lista)+operacion.simplificarConjunto(operacionInterseccion.getConjunto2(),lista);
            }  
        }        
        
        
        if (operacion instanceof Complemento operacionComplemento){
            //Doble Complemento
            if(operacionComplemento.getConjunto() instanceof Complemento operacionDobleComplemento){
                if(operacionDobleComplemento.getConjunto() instanceof DevolverElementos conjuntoSimplificado){
                    System.out.println("Se uso doble complemento normal");
                    if(!lista.contains("Ley de Doble Complemento")){
                            lista.add("Ley de Doble Complemento");
                    }
                    return "{"+conjuntoSimplificado.nombreConjunto+"}";
                }else{
                    System.out.println("Se uso doble complemento con llamada de función");
                    if(!lista.contains("Ley de Doble Complemento")){
                            lista.add("Ley de Doble Complemento");
                    }
                    return operacion.simplificarConjunto(operacionDobleComplemento.getConjunto(),lista);
                }
            //Leyes de Morgan
            }else if(operacionComplemento.getConjunto() instanceof Union operacionUnion){
                if (operacionUnion.conjunto1 instanceof DevolverElementos conjuntoPrimero && operacionUnion.conjunto2 instanceof DevolverElementos conjuntoSegundo){
                    System.out.println("Se uso leyes de morgan normal unión");
                    if(!lista.contains("Ley de DeMorgan")){
                            lista.add("Ley de DeMorgan");
                    }
                    return "&^{"+conjuntoPrimero.nombreConjunto+"}^{"+conjuntoSegundo.nombreConjunto+"}";
                }else{
                    System.out.println("Se uso leyes de morgan con llamadas de funciones unión");
                    if(!lista.contains("Ley de DeMorgan")){
                            lista.add("Ley de DeMorgan");
                    }
                    return "&^"+operacion.simplificarConjunto(operacionUnion.conjunto1,lista)+"^"+operacion.simplificarConjunto(operacionUnion.conjunto2,lista);
                }
            }else if(operacionComplemento.getConjunto() instanceof Interseccion operacionInterseccion){
                if (operacionInterseccion.getConjunto1() instanceof DevolverElementos conjuntoPrimero && operacionInterseccion.getConjunto2() instanceof DevolverElementos conjuntoSegundo){
                    System.out.println("Se uso leyes de morgan normal en intersección");
                    if(!lista.contains("Ley de DeMorgan")){
                            lista.add("Ley de DeMorgan");
                    }
                    return "U^{"+conjuntoPrimero.nombreConjunto+"}^{"+conjuntoSegundo.nombreConjunto+"}";
                }else{
                    System.out.println("Se utilizo leyes de morgan con funciones en intersección");
                    if(!lista.contains("Ley de DeMorgan")){
                            lista.add("Ley de DeMorgan");
                    }
                    return "U^"+operacion.simplificarConjunto(operacionInterseccion.getConjunto1(),lista)+"^"+operacion.simplificarConjunto(operacionInterseccion.getConjunto2(),lista);
                }
            }else{
                System.out.println("Se uso el else en complemento");
                return "^"+operacion.simplificarConjunto(operacionComplemento.getConjunto(),lista);
            }
            
        }
        
        if(operacion instanceof DevolverElementos nombreFinal){
            System.out.println("Se devuelve el nombre del conjunto");
            return "{"+nombreFinal.nombreConjunto+"}";
        }
        
        if(operacion instanceof Diferencia operacionDiferencia){
            if(operacionDiferencia.getConjunto1() instanceof DevolverElementos operacionIzquierda && operacionDiferencia.getConjunto2() instanceof DevolverElementos operacionDerecha){
                System.out.println("Se uso diferencia normal");
                return "-{"+operacionIzquierda.nombreConjunto+"}{"+operacionDerecha.nombreConjunto+"}";
            }else{
                System.out.println("Se uso diferencia con funciones ");
               return "-"+operacion.simplificarConjunto(operacionDiferencia.getConjunto1(),lista)+operacion.simplificarConjunto(operacionDiferencia.getConjunto2(),lista);
            }
        }
        System.out.println("No se hizo nada");
        return "";
    }

}
