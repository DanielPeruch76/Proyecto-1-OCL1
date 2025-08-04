/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Reporte;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.LinkedList;

/**
 *
 * @author danie
 */
public class Errores {
    public String error,detalle, columna, fila;
    public static LinkedList<Errores> lista_errores = new LinkedList<>();
    
    public Errores(String error, String detalle, String columna,String fila) {
        this.error=error;
        this.detalle=detalle;
        this.columna=columna;
        this.fila=fila;
    }
    
    public String DevolverError() {
        return error;
    }
    
    public String DevolverDetalle() {
        return detalle;
    }
    public String DevolverColumna() {
        return columna;
    }
    public String DevolverFila(){
        return fila;
    }
    
    public static void GuardarError(String error, String detalle, String columna,String fila){
        Errores nuevo=new Errores(error,detalle,columna,fila);
        lista_errores.add(nuevo);
    }
    
    public static void MostrarErrores() throws IOException{
            FileWriter archivo = null;
            PrintWriter escritor = null;
            int conteo=1;
            archivo = new FileWriter("tablaErrores.html");
            escritor= new PrintWriter(archivo);
            escritor.println("<html>");
            escritor.println("<head><title>Errores</title></head>");    
            escritor.println("<body style=\"background-color:rgb(6, 51, 103); font-family: 'Gill Sans', 'Gill Sans MT', Calibri, 'Trebuchet MS', sans-serif;\">");
            escritor.println("<table style=\"background-color: beige;\" align=\"center\" border=\"1\">" );
            escritor.println("<tr>");
            escritor.println("<td style=\"text-align: center; background-color:black; color: hsl(180, 100%, 50%); font-family:Impact, Haettenschweiler, 'Arial Narrow Bold', sans-serif;\">#</td>");
            escritor.println("<td style=\"text-align: center; background-color:black; color: hsl(180, 100%, 50%); font-family:Impact, Haettenschweiler, 'Arial Narrow Bold', sans-serif;\">Error</td>");
            escritor.println("<td style=\"text-align: center; background-color:black; color: hsl(180, 100%, 50%); font-family:Impact, Haettenschweiler, 'Arial Narrow Bold', sans-serif;\">Detalle</td>");
            escritor.println("<td style=\"text-align: center; background-color:black; color: hsl(180, 100%, 50%); font-family:Impact, Haettenschweiler, 'Arial Narrow Bold', sans-serif;\">Fila</td>");
            escritor.println("<td style=\"text-align: center; background-color:black; color: hsl(180, 100%, 50%); font-family:Impact, Haettenschweiler, 'Arial Narrow Bold', sans-serif;\">Columna</td>");
            escritor.println("</tr>");
            for(Errores error_encontrado:lista_errores){
                escritor.println("<tr>");
                escritor.println("<td style=\"text-align: center;\">"+String.valueOf(conteo)+"</td>");
                escritor.println("<td style=\"text-align: center;\">"+error_encontrado.DevolverError()+"</td>");
                escritor.println("<td style=\"text-align: center;\">"+error_encontrado.DevolverDetalle()+"</td>");
                escritor.println("<td style=\"text-align: center;\">"+error_encontrado.DevolverFila()+"</td>");
                escritor.println("<td style=\"text-align: center;\">"+error_encontrado.DevolverColumna()+"</td>");
                escritor.println("</tr>");
                conteo=conteo+1;
            }
            escritor.println("</table>");
            escritor.println("</body>");
            escritor.println("</html>");
            escritor.close();
            System.out.println("Generado exitosamente");
    }
}
