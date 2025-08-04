/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoGlobal;

import Reporte.ArchivoJson;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author danie
 */
public class VariablesEstaticas {
    public static ArrayList<ArchivoJson> listaDatos=new ArrayList<>();
    public static String cadenaAnalizar="";
    public static String cadenaConsola="";
    public static void reporteJson(ArrayList<ArchivoJson> listaDatos){
        try(FileWriter archivo=new FileWriter("Reporte.Json")){
            archivo.write("{\n"+contenido(listaDatos)+"}");
        }catch(IOException e){
            System.out.println("Hubo un error al crear el archivo de reporte");
            e.printStackTrace();
        }
    
    }
    public static String contenido(ArrayList<ArchivoJson> listaDatos){
        StringBuilder datos=new StringBuilder();
        for(int i=0;i<listaDatos.size()-1;i++){
            datos.append("\t\"").append(listaDatos.get(i).getNombreOperacion()).append("\":");
            if(!listaDatos.get(i).getLeyesUtilizadas().isEmpty()){
                datos.append("{\n");
                datos.append("\t\t\"leyes\":[\n");
                for(int j=0;j<listaDatos.get(i).getLeyesUtilizadas().size()-1;j++){
                    datos.append("\t\t\t\t\"").append(listaDatos.get(i).getLeyesUtilizadas().get(j)).append("\",\n");
                }
                datos.append("\t\t\t\t\"").append(listaDatos.get(i).getLeyesUtilizadas().get(listaDatos.get(i).getLeyesUtilizadas().size()-1)).append("\"\n");
                datos.append("\t\t\t\t],\n");
                datos.append("\t\t\"conjunto simplificado\":\"").append(listaDatos.get(i).getConjuntoSimplificado()).append("\"\n");
                datos.append("\t},\n");
            }else{
                datos.append("\"No se puede simplificar la operación\",\n");
            }
        }
        datos.append("\t\"").append(listaDatos.get(listaDatos.size()-1).getNombreOperacion()).append("\":");
        if(!listaDatos.get(listaDatos.size()-1).getLeyesUtilizadas().isEmpty()){
                datos.append("{\n");
                datos.append("\t\t\"leyes\":[\n");
                for(int j=0;j<listaDatos.get(listaDatos.size()-1).getLeyesUtilizadas().size()-1;j++){
                    datos.append("\t\t\t\t\"").append(listaDatos.get(listaDatos.size()-1).getLeyesUtilizadas().get(j)).append("\",\n");
                }
                datos.append("\t\t\t\t\"").append(listaDatos.get(listaDatos.size()-1).getLeyesUtilizadas().get(listaDatos.get(listaDatos.size()-1).getLeyesUtilizadas().size()-1)).append("\"\n");
                datos.append("\t\t\t\t],\n");
                datos.append("\t\t\"conjunto simplificado\":\"").append(listaDatos.get(listaDatos.size()-1).getConjuntoSimplificado()).append("\"\n");
                datos.append("\t}\n");
                
            }else{
                datos.append("\"No se puede simplificar la operación\"\n");
            }
        
       
        return datos.toString();
    }
    
    public static Object [] devolverConjuntos(String cadenaOriginal){
        String cadenaArreglada="";
        ArrayList<String> listaConjuntos=new ArrayList<>();
        boolean bandera=false;
        while(cadenaOriginal.length()!=0){
            bandera=false;
            for(int i=0;i<cadenaOriginal.length();i++){
                char s=cadenaOriginal.charAt(i);
                if(s=='{'){
                    cadenaArreglada+=cadenaOriginal.substring(0,i);
                    cadenaOriginal=cadenaOriginal.substring(i+1);
                    for(int j=0;j<cadenaOriginal.length();j++){
                        if(cadenaOriginal.charAt(j)=='}'){
                            String nombreConjunto=cadenaOriginal.substring(0, j);
                            if(!listaConjuntos.contains(nombreConjunto)|| listaConjuntos.isEmpty()){
                                listaConjuntos.add(nombreConjunto);                            
                            }
                            if(!listaConjuntos.isEmpty() && listaConjuntos.get(0).equals(nombreConjunto)){
                                    cadenaArreglada+="A";
                            }else if(listaConjuntos.size()>=2 && listaConjuntos.get(1).equals(nombreConjunto)){
                                    cadenaArreglada+="B";
                            }else if(listaConjuntos.size()>=3 && listaConjuntos.get(2).equals(nombreConjunto)){
                                    cadenaArreglada+="C";
                            }else if(listaConjuntos.size()>=4 && listaConjuntos.get(3).equals(nombreConjunto)){
                                    cadenaArreglada+="D";
                            }
                            cadenaOriginal=cadenaOriginal.substring(j+1);
                            bandera=true;
                            break;
                        }
                    }
                }
                if(bandera==true){
                break;
                }
            }
        }
        
        return new Object[]{cadenaArreglada,listaConjuntos};
    }
}
