/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package danper_76_ocl1_proyecto1;

import Analizador.Lexer;
import Analizador.parser;
import Arbol.TablaSimbolos;
import Interfaces.Instruccion;
import Reporte.ArchivoJson;
import Reporte.Errores;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.LinkedList;
import javax.swing.JFrame;

/**
 *
 * @author danie
 */
public class DanPer_76_OCL1_Proyecto1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        Interfaz entorno=new Interfaz();
        entorno.setVisible(true);
          String input1 = """
                        {
                        #ESTO ES UN COMENTARIOOOOOOOOOOO
                        <! COMENTARIO 
                          DE
                          MUCHAS
                          LÍNEAS!>
                        CONJ:setA -> !, 9;
                        CONJ:setB-> 5,6,9;
                        OPERA:op1 -> U U ^ ^ {setA} {setA} {setB};
                        }
                        """;
          //Analizar(input1);
       /* Lexer scanner = new Lexer(new StringReader(input1));
        parser parser = new parser(scanner);
        LinkedList<Instruccion> AST = null;
        TablaSimbolos environment = new TablaSimbolos();

        try {
            parser.parse();
            AST = parser.AST;
        } catch (Exception ex) {
            System.out.println("Excepción capturada: " + ex.getMessage());
        } finally {
            if (!scanner.lexicalErrors.isEmpty()) {
                System.out.println("Errores lexicos:");
                for (String err : scanner.lexicalErrors) {
                    System.out.println(err); 
                }
            }

            if (!parser.syntaxErrors.isEmpty()) {
                System.out.println("Errores sintacticos:");
                for (String err : parser.syntaxErrors) {
                    System.out.println(err);
                }
            }
            if (AST != null && parser.syntaxErrors.isEmpty()) {
                for (Instruccion s : AST) {
                    s.interpretar(environment);
                }
                System.out.println("Resultado Consola: \n"+environment.getCadenaResultado());
                for (ArchivoJson datos: ManejoGlobal.VariablesEstaticas.listaDatos){
                    System.out.println(datos.getNombreOperacion());
                    System.out.println(datos.getConjuntoSimplificado());
                    System.out.println(datos.getLeyesUtilizadas());
                }
                ManejoGlobal.VariablesEstaticas.reporteJson(ManejoGlobal.VariablesEstaticas.listaDatos);
                Reporte.GraficasConjuntos.Graficar();
            }
        }*/
    }
    
    public static void Analizar(String entrada) throws IOException{
        System.out.println("Se entro ");
        Lexer scanner = new Lexer(new StringReader(entrada));
        parser parser = new parser(scanner);
        LinkedList<Instruccion> AST = null;
        TablaSimbolos environment = new TablaSimbolos();

        try {
            parser.parse();
            AST = parser.AST;
            System.out.println("Se entro al try");
        } catch (Exception ex) {
            System.out.println("Excepción capturada: " + ex.getMessage());
            System.out.println("se entro al catch");
        } finally {
            if (!Reporte.Errores.lista_errores.isEmpty()) {
                /*Reporte.Tokens.MostrarTokens();
                Reporte.Errores.MostrarErrores();
                Reporte.Tokens.lista_tokens.clear();
                Reporte.Errores.lista_errores.clear();*/
                System.out.println("Hay errores, por favor corregir los errores indicados en el reporte de errores");
            }
            System.out.println("se entro al finally");
            if (AST != null && Reporte.Errores.lista_errores.isEmpty()) {
                System.out.println("se entro al if");
                for (Instruccion s : AST) {
                    s.interpretar(environment);
                    System.out.println("se entro al for");
                }
                System.out.println("Resultado Consola: \n"+environment.getCadenaResultado());
                ManejoGlobal.VariablesEstaticas.cadenaConsola=environment.getCadenaResultado();
                for (ArchivoJson datos: ManejoGlobal.VariablesEstaticas.listaDatos){
                    System.out.println(datos.getNombreOperacion());
                    System.out.println(datos.getConjuntoSimplificado());
                    System.out.println(datos.getLeyesUtilizadas());
                }
                ManejoGlobal.VariablesEstaticas.reporteJson(ManejoGlobal.VariablesEstaticas.listaDatos);
                ManejoGlobal.VariablesEstaticas.listaDatos.clear();
                ManejoGlobal.Graficas.id_conjunto=1;
                System.out.println("se salio");
                /*Reporte.Tokens.MostrarTokens();
                Reporte.Errores.MostrarErrores();
                Reporte.Tokens.lista_tokens.clear();
                Reporte.Errores.lista_errores.clear();*/
            }
        }
    }
        
}
 
