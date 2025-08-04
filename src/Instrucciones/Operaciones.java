/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Instrucciones;

import Arbol.TablaSimbolos;
import Expresiones.Complemento;
import Expresiones.DevolverElementos;
import Expresiones.Diferencia;
import Expresiones.Interseccion;
import Expresiones.Union;
import Interfaces.Expresion;
import Interfaces.Instruccion;
import Reporte.ArchivoJson;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 *
 * @author danie
 */
public class Operaciones implements Instruccion {
    private final Expresion operacion;
    private final String nombreOperacion;
    private ArrayList<String> leyesUtilizadas = new ArrayList<>();
    private String conjuntoFinalSimplificado="";

    public Operaciones(Expresion operacion,String nombreOperacion) {
        this.operacion = operacion;
        this.nombreOperacion=nombreOperacion;
    }
    
    private Expresion simplificar(Expresion operacion){
        
        if (operacion instanceof Union operacionUnion){
            if (operacionUnion.conjunto1 instanceof DevolverElementos conjuntoPrimero && operacionUnion.conjunto2 instanceof DevolverElementos conjuntoSegundo){
                if (conjuntoPrimero.nombreConjunto.equals(conjuntoSegundo.nombreConjunto)){
                    leyesUtilizadas.add("Ley de Idempotencia");
                    return operacionUnion.conjunto1;
                }
            }
        }
        
        if (operacion instanceof Complemento operacionComplemento){
            if(operacionComplemento.getConjunto() instanceof Complemento operacionDobleComplemento){
                leyesUtilizadas.add("Ley de Doble Complemento");
                return operacionDobleComplemento.getConjunto();
            }
        }
      
        return operacion;
    }
    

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
 
    
       
    @Override
    public void interpretar(TablaSimbolos tablaDeSimbolos) {
        
        Set<Character> operacionOriginal=operacion.evaluar(tablaDeSimbolos);
        Expresion declaracionSimplificada=simplificar(operacion);
        //leyesUtilizadas.add(operacion.simplificar(declaracionSimplificada));
        conjuntoFinalSimplificado=simplificarConjunto(operacion,leyesUtilizadas);
        Set<Character> operacionSimplificada=declaracionSimplificada.evaluar(tablaDeSimbolos);
        System.out.println("Resultado de la operación original: " + operacionOriginal);
        System.out.println("Resultado de la operación simplificada: " + operacionSimplificada);
        ManejoGlobal.VariablesEstaticas.listaDatos.add(new ArchivoJson(nombreOperacion,conjuntoFinalSimplificado,leyesUtilizadas));
        //Object[] resultado=ManejoGlobal.CrearImagen.decidirGrafica(nombreOperacion, conjuntoFinalSimplificado);
        //int opcionGraficar=(Integer)resultado[0];
        //ArrayList<String> conjuntosGraficar=(ArrayList<String>)resultado[1];
        //ManejoGlobal.CrearImagen.generarImagenOperacion(opcionGraficar, conjuntosGraficar);
        Object[] resultado=ManejoGlobal.VariablesEstaticas.devolverConjuntos(conjuntoFinalSimplificado);
        String cadenaReducida=String.valueOf(resultado[0]);
        ArrayList<String> nombreConjuntos=(ArrayList<String>)resultado[1];
        ManejoGlobal.Graficas.crearGraficas(cadenaReducida, nombreConjuntos, nombreOperacion,conjuntoFinalSimplificado);
        ManejoGlobal.Graficas.tamanio++;
        if (!leyesUtilizadas.isEmpty()) {
            System.out.println("Leyes aplicadas:");
            for (String ley:leyesUtilizadas) {
                System.out.println("- " + ley);
            }
        } else {
            System.out.println("No se aplicaron leyes de simplificación.");
        }
        tablaDeSimbolos.agregarConjunto(nombreOperacion, operacionSimplificada);
        if(tablaDeSimbolos.contieneConjunto(nombreOperacion)){
            System.out.println("Se agrego la operación");
        }
        System.out.println("Conjunto Simplificado "+conjuntoFinalSimplificado);
        
    }
    
}
