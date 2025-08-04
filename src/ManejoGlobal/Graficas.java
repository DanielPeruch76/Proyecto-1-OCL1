/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoGlobal;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import javax.imageio.ImageIO;

/**
 *
 * @author danie
 */
public class Graficas {
    
    public static int id_conjunto=1;
    public static int tamanio=1;
    public static void crearGraficas(String conjuntoSimplificado,ArrayList<String> nombreConjuntos,String nombreOperacion,String cadenaOperacion){
        switch (nombreConjuntos.size()) {
            case 1 -> {
                if(conjuntoSimplificado.contains("^")){
                    opcionGraficar1(conjuntoSimplificado,nombreConjuntos,nombreOperacion,cadenaOperacion);
                    System.out.println("Se grafica un complemento");
                }else{
                    opcionGraficarSolo(conjuntoSimplificado,nombreConjuntos,nombreOperacion,cadenaOperacion);
                    System.out.println("Se grafica un solo conjunto");
                }                
            }
            case 2 -> {
                opcionGraficar2(conjuntoSimplificado,nombreConjuntos,nombreOperacion,cadenaOperacion);
            }
            case 3 -> {
                opcionGraficar3(conjuntoSimplificado,nombreConjuntos,nombreOperacion,cadenaOperacion);
            }
            case 4 -> {
                opcionGraficar4(conjuntoSimplificado,nombreConjuntos,nombreOperacion,cadenaOperacion);
            }
            default -> {
                opcionDefault();
            }
        }
        
        
    }
    public static void opcionGraficar2(String conjuntoSimplificado,ArrayList<String> nombreConjuntos,String nombreOperacion,String cadenaOperacion){
        
        Area conjuntoA = new Area(new Ellipse2D.Double(100, 100, 200, 200)); 
        Area conjuntoB = new Area(new Ellipse2D.Double(200, 100, 200, 200)); 
        ContruccionConjuntos operacionConjuntos=new ContruccionConjuntos();
        operacionConjuntos.generarCOnjuntosOpcion2(conjuntoSimplificado, conjuntoA, conjuntoB,nombreConjuntos,nombreOperacion,cadenaOperacion);
        guardarImagen(operacionConjuntos.imagenGraficadaFinal, "diagrama_venn_" + id_conjunto + ".png");
        id_conjunto+=1;
    }
    
    public static void opcionGraficar3(String conjuntoSimplificado,ArrayList<String> nombreConjuntos,String nombreOperacion,String cadenaOperacion){
        
        Area conjuntoA = new Area(new Ellipse2D.Double(100, 100, 200, 200)); 
        Area conjuntoB = new Area(new Ellipse2D.Double(200, 100, 200, 200)); 
        Area conjuntoC = new Area(new Ellipse2D.Double(150, 200, 200, 200));  

        ContruccionConjuntos operacionConjuntos=new ContruccionConjuntos();
        operacionConjuntos.generarConjuntosOpcion3(conjuntoSimplificado, conjuntoA, conjuntoB, conjuntoC,nombreConjuntos,nombreOperacion,cadenaOperacion);
        guardarImagen(operacionConjuntos.imagenGraficadaFinal,"diagrama_venn_" + id_conjunto + ".png");
        id_conjunto+=1;
    
    }
    
    public static void opcionGraficar4(String conjuntoSimplificado,ArrayList<String> nombreConjuntos,String nombreOperacion, String cadenaOperacion){
        Area conjuntoA = new Area(new Ellipse2D.Double(100, 100, 200, 200)); 
        Area conjuntoB = new Area(new Ellipse2D.Double(200, 100, 200, 200)); 
        Area conjuntoC = new Area(new Ellipse2D.Double(150, 150, 200, 200)); 
        Area conjuntoD = new Area(new Ellipse2D.Double(150, 50, 200, 200));  
        ContruccionConjuntos operacionConjuntos=new ContruccionConjuntos();
        operacionConjuntos.generarConjuntosOpcion4(conjuntoSimplificado, conjuntoA, conjuntoB, conjuntoC,conjuntoD,nombreConjuntos,nombreOperacion,cadenaOperacion);
        guardarImagen(operacionConjuntos.imagenGraficadaFinal,"diagrama_venn_" + id_conjunto + ".png");
        id_conjunto+=1;
    }
    
    public static void opcionGraficar1(String conjuntoSimplificado,ArrayList<String> nombreConjuntos,String nombreOperacion,String cadenaOperacion){
        Area conjuntoA = new Area(new Ellipse2D.Double(150, 100, 200, 200));
        ContruccionConjuntos operacionConjuntos=new ContruccionConjuntos();
        operacionConjuntos.generarConjuntosOpcion1(conjuntoSimplificado, conjuntoA,nombreConjuntos,nombreOperacion,cadenaOperacion);
        guardarImagen(operacionConjuntos.imagenGraficadaFinal,"diagrama_venn_" + id_conjunto + ".png");
        id_conjunto+=1;
    }
    public static void opcionGraficarSolo(String conjuntoSimplificado,ArrayList<String> nombreConjuntos,String nombreOperacion, String cadenaOperacion){
        Area conjuntoA = new Area(new Ellipse2D.Double(150, 100, 200, 200));
        ContruccionConjuntos operacionConjuntos=new ContruccionConjuntos();
        operacionConjuntos.generarConjuntosOpcionSolo(conjuntoSimplificado, conjuntoA,nombreConjuntos,nombreOperacion,cadenaOperacion);
        guardarImagen(operacionConjuntos.imagenGraficadaFinal,"diagrama_venn_" + id_conjunto + ".png");
        id_conjunto+=1;
    }
    public static void opcionDefault(){
            BufferedImage imagenConjunto = new BufferedImage(500, 400, BufferedImage.TYPE_INT_ARGB);
            Graphics2D grafico = imagenConjunto.createGraphics();

            Color colorConjuntoA = new Color(100, 149, 237, 150); 
            Color colorConjuntoB = new Color(100, 149, 237, 150);  
            Color interseccion = new Color(144, 238, 144, 150); 
            
            grafico.setBackground(Color.WHITE);
            grafico.clearRect(0, 0, 500, 400);
        
            int ejeXconjuntoA = 100, ejeYConjutoA = 100;
            int diametro = 200;
            int ejeXConjuntoB = 200, ejeYConjuntoB = 100;

            grafico.setColor(colorConjuntoA);
            grafico.fillOval(ejeXconjuntoA, ejeYConjutoA, diametro, diametro);

            grafico.setColor(colorConjuntoB);
            grafico.fillOval(ejeXConjuntoB, ejeYConjuntoB, diametro, diametro);

            Area interseccionCreada = new Area(new Ellipse2D.Double(ejeXconjuntoA, ejeYConjutoA, diametro, diametro));
            interseccionCreada.intersect(new Area(new Ellipse2D.Double(ejeXConjuntoB, ejeYConjuntoB, diametro, diametro)));
            grafico.setColor(interseccion);
            grafico.fill(interseccionCreada);

            grafico.setColor(Color.BLACK);
            grafico.drawOval(ejeXconjuntoA, ejeYConjutoA, diametro, diametro);
            grafico.drawOval(ejeXConjuntoB, ejeYConjuntoB, diametro, diametro);

            grafico.setColor(Color.BLACK);
            grafico.setFont(new Font("Arial", Font.BOLD, 20));
            grafico.drawString("operacion1", 50, 30);
            grafico.drawString("DefaultAB", 400, 30);

            grafico.setFont(new Font("Arial", Font.PLAIN, 16));
            grafico.drawString("Conjunto1", ejeXconjuntoA + diametro / 4, ejeYConjutoA + diametro + 20);
            grafico.drawString("Conjunto2", ejeXConjuntoB + diametro / 4, ejeYConjuntoB + diametro + 20);
            grafico.dispose();

            grafico.dispose();

            String nombreOperacionCreada = "diagrama_venn_" + id_conjunto++ + ".png";
            String rutaGuaradar = obtenerRutaGuardar();
            if (rutaGuaradar != null) {
                File imagenOperacionObtendia = new File(rutaGuaradar, nombreOperacionCreada);
                try {
                    ImageIO.write(imagenConjunto, "png", imagenOperacionObtendia);
                    System.out.println("Imagen guardada en: " + imagenOperacionObtendia.getAbsolutePath());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("No se pudo determinar la ruta del paquete.");
            }
            id_conjunto+=1;
        }
    
    private static String obtenerRutaGuardar() {
        try {
            String ruta = Graficas.class.getProtectionDomain().getCodeSource().getLocation().getPath();
            String rutaDecodificada = URLDecoder.decode(ruta, "UTF-8");
            File archivo = new File(rutaDecodificada);
            return archivo.getParent();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    
    public static void guardarImagen(BufferedImage imagenConjunto, String nombreOperacionCreada) {
        String rutaGuaradar = obtenerRutaGuardar();
        if (rutaGuaradar !=null){
            File imagenOperacionObtenida = new File(rutaGuaradar, nombreOperacionCreada);
            try {       
                ImageIO.write(imagenConjunto, "png", imagenOperacionObtenida);
                System.out.println("Imagen guardada en: " + imagenOperacionObtenida.getAbsolutePath());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }else {
            System.out.println("No se pudo determinar la ruta del paquete.");
        }
    }
          
    
}
