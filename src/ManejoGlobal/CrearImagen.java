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
public class CrearImagen {
    private static int idImagenCrear = 0;
    private static int idOperacionCrear = 0;
  
    public static Object[] decidirGrafica(String nombreOperacion, String operacion) {
        ArrayList<String> nombreConjuntos = new ArrayList<>();
        int opcion = 0;
        String conjunto1 = "";
        String conjunto2 = "";
        String cadenaActual = "";

        if (operacion.charAt(0) == 'U') {
            if (operacion.charAt(1) == '{') {
                cadenaActual = operacion.substring(2);
                for (int i = 0; i < cadenaActual.length(); i++) {
                    char c = cadenaActual.charAt(i);
                    if (c == '}') {
                        conjunto1 = cadenaActual.substring(0, i);
                        cadenaActual = cadenaActual.substring(i + 1);
                        break;
                    }
                }
                if (!cadenaActual.isEmpty() && cadenaActual.charAt(0) == '{') {
                    cadenaActual = cadenaActual.substring(1); 
                    for (int i = 0; i < cadenaActual.length(); i++) {
                        char c = cadenaActual.charAt(i);
                        if (c == '}') {
                            conjunto2 = cadenaActual.substring(0, i);
                            opcion = 0; 
                            break;
                        }
                    }
                }
            }
        } else if (operacion.charAt(0) == '&') {
            if (operacion.charAt(1) == '{') {
                cadenaActual = operacion.substring(2);
                for (int i = 0; i < cadenaActual.length(); i++) {
                    char c = cadenaActual.charAt(i);
                    if (c == '}') {
                        conjunto1 = cadenaActual.substring(0, i);
                        cadenaActual = cadenaActual.substring(i + 1);
                        break;
                    }
                }
                if (!cadenaActual.isEmpty() && cadenaActual.charAt(0) == '{') {
                    cadenaActual = cadenaActual.substring(1); 
                    for (int i = 0; i < cadenaActual.length(); i++) {
                        char c = cadenaActual.charAt(i);
                        if (c == '}') {
                            conjunto2 = cadenaActual.substring(0, i);
                            opcion = 1; 
                            break;
                        }
                    }
                }
            }
        } else if (operacion.charAt(0) == '-') {
            if (operacion.charAt(1) == '{') {
                cadenaActual = operacion.substring(2);
                for (int i = 0; i < cadenaActual.length(); i++) {
                    char c = cadenaActual.charAt(i);
                    if (c == '}') {
                        conjunto1 = cadenaActual.substring(0, i);
                        cadenaActual = cadenaActual.substring(i + 1);
                        break;
                    }
                }
                if (!cadenaActual.isEmpty() && cadenaActual.charAt(0) == '{') {
                    cadenaActual = cadenaActual.substring(1); 
                    for (int i = 0; i < cadenaActual.length(); i++) {
                        char c = cadenaActual.charAt(i);
                        if (c == '}') {
                            conjunto2 = cadenaActual.substring(0, i);
                            opcion = 2; 
                            break;
                        }
                    }
                }
            }
        } else if (operacion.charAt(0) == '^') {
            if (operacion.charAt(1) == '{') {
                cadenaActual = operacion.substring(2);
                for (int i = 0; i < cadenaActual.length(); i++) {
                    char c = cadenaActual.charAt(i);
                    if (c == '}') {
                        conjunto1 = cadenaActual.substring(0, i);
                        opcion = 3; 
                        break;
                    }
                }
            }
        } else {
            opcion = 77; 
        }

        nombreConjuntos.add(nombreOperacion);
        nombreConjuntos.add(conjunto1);
        nombreConjuntos.add(conjunto2);
        return new Object[]{opcion, nombreConjuntos};
    }

    

    public static void generarImagenOperacion(int opcion,ArrayList<String> conjuntos) {
        if(opcion==0){
            BufferedImage imagenConjuntos = new BufferedImage(500, 400, BufferedImage.TYPE_INT_ARGB);
            Graphics2D grafico = imagenConjuntos.createGraphics();
            Color colorConjuntos = new Color(124, 100, 237);
            Color colorBorde = Color.BLACK;
            int ejeXConjutoA = 100, ejeYConjuntoA = 100;
            int ejeXConjuntoB = 200, ejeyConjuntoB = 100;
            int diametro = 200;
            
            grafico.setBackground(Color.WHITE);
            grafico.clearRect(0, 0, 500, 400);
            
            grafico.setColor(colorConjuntos);
            grafico.fillOval(ejeXConjutoA, ejeYConjuntoA, diametro, diametro);
            grafico.fillOval(ejeXConjuntoB, ejeyConjuntoB, diametro, diametro);
            
            grafico.setColor(colorBorde);
            grafico.drawOval(ejeXConjutoA, ejeYConjuntoA, diametro, diametro);
            grafico.drawOval(ejeXConjuntoB, ejeyConjuntoB, diametro, diametro);
            
            grafico.setColor(Color.BLACK);
            grafico.setFont(new Font("Arial", Font.BOLD, 20));
            grafico.drawString(conjuntos.get(0), 50, 30);
            grafico.drawString("UAB", 400, 30);
            
            grafico.setFont(new Font("Arial", Font.PLAIN, 16));
            grafico.drawString(conjuntos.get(1), ejeXConjutoA + diametro / 4, ejeYConjuntoA + diametro + 20);
            grafico.drawString(conjuntos.get(2), ejeXConjuntoB + diametro / 4, ejeyConjuntoB + diametro + 20);
            
            grafico.dispose();

            String nombreImagen = "diagrama_venn_" + idImagenCrear++ + ".png";
            String rutaGuardar = obtenerRutaGuardar();
            if (rutaGuardar != null) {
                File imagenCreada = new File(rutaGuardar, nombreImagen);
                try {
                    ImageIO.write(imagenConjuntos, "png", imagenCreada);
                    System.out.println("Imagen guardada en: " + imagenCreada.getAbsolutePath());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("No se pudo determinar la ruta donde guardar");
            }

            idOperacionCrear+=1;
            
        }else if(opcion==1){
            BufferedImage imagenConjuntos = new BufferedImage(500, 400, BufferedImage.TYPE_INT_ARGB);
            Graphics2D grafico = imagenConjuntos.createGraphics();

            Color colorConjuntoA = new Color(100, 149, 237, 150); 
            Color colorConjuntoB = new Color(100, 149, 237, 150);  
            Color colorInterseccion = new Color(144, 238, 144, 150); 
            
            grafico.setBackground(Color.WHITE);
            grafico.clearRect(0, 0, 500, 400);
            
            int ejexConjuntoA = 100, eyeYConjutoA = 100;
            int ejeXConjuntoB = 200, ejeYConjuntoB = 100;
            int diametro=200;

            grafico.setColor(colorConjuntoA);
            grafico.fillOval(ejexConjuntoA, eyeYConjutoA, diametro, diametro);
            grafico.setColor(colorConjuntoB);
            grafico.fillOval(ejeXConjuntoB, ejeYConjuntoB, diametro, diametro);

            Area interseccion = new Area(new Ellipse2D.Double(ejexConjuntoA, eyeYConjutoA, diametro, diametro));
            interseccion.intersect(new Area(new Ellipse2D.Double(ejeXConjuntoB, ejeYConjuntoB, diametro, diametro)));
            grafico.setColor(colorInterseccion);
            grafico.fill(interseccion);

            grafico.setColor(Color.BLACK);
            grafico.drawOval(ejexConjuntoA, eyeYConjutoA, diametro, diametro);
            grafico.drawOval(ejeXConjuntoB, ejeYConjuntoB, diametro, diametro);

            grafico.setColor(Color.BLACK);
            grafico.setFont(new Font("Arial", Font.BOLD, 20));
            grafico.drawString(conjuntos.get(0), 50, 30);
            grafico.drawString("&AB", 400, 30);

            grafico.setFont(new Font("Arial", Font.PLAIN, 16));
            grafico.drawString(conjuntos.get(1), ejexConjuntoA + diametro / 4, eyeYConjutoA + diametro + 20);
            grafico.drawString(conjuntos.get(2), ejeXConjuntoB + diametro / 4, ejeYConjuntoB + diametro + 20);

            grafico.dispose();

            String nombreImagenCreada = "diagrama_venn_" + idImagenCrear++ + ".png";
            String rutaGuardar = obtenerRutaGuardar();
            if (rutaGuardar != null) {
                File imagenCreada = new File(rutaGuardar, nombreImagenCreada);
                try {
                    ImageIO.write(imagenConjuntos, "png", imagenCreada);
                    System.out.println("Imagen guardada en: " + imagenCreada.getAbsolutePath());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("No se pudo determinar la ruta donde se va a guaradar la imagen");
            }        
        }else if(opcion==2){
            BufferedImage imagenConjunto = new BufferedImage(500, 400, BufferedImage.TYPE_INT_ARGB);
            Graphics2D grafico = imagenConjunto.createGraphics();
            Color colorConjuntoA = new Color(144, 238, 144); 
            Color colorConjunoB = new Color(100, 149, 237);  
            Color colorInterseccion = new Color(100, 149, 237); 
            
            grafico.setBackground(Color.WHITE);
            grafico.clearRect(0, 0, 500, 400);
            
            int ejeXConjuntoA = 100, ejeYConjuntoA = 100; 
            int diametro = 200;
            int ejeXConjuntoB = 200, ejeYConjuntoB = 100;

            grafico.setColor(colorConjuntoA);
            grafico.fillOval(ejeXConjuntoA, ejeYConjuntoA, diametro, diametro);

            grafico.setColor(colorConjunoB);
            grafico.fillOval(ejeXConjuntoB, ejeYConjuntoB, diametro, diametro);

            Area interseccion = new Area(new Ellipse2D.Double(ejeXConjuntoA, ejeYConjuntoA, diametro, diametro));
            interseccion.intersect(new Area(new Ellipse2D.Double(ejeXConjuntoB, ejeYConjuntoB, diametro, diametro)));
            grafico.setColor(colorInterseccion);
            grafico.fill(interseccion);

            grafico.setColor(Color.BLACK);
            grafico.drawOval(ejeXConjuntoA, ejeYConjuntoA, diametro, diametro);
            grafico.drawOval(ejeXConjuntoB, ejeYConjuntoB, diametro, diametro);

            grafico.setColor(Color.BLACK);
            grafico.setFont(new Font("Arial", Font.BOLD, 20));
            grafico.drawString(conjuntos.get(0), 50, 30);
            grafico.drawString("-AB", 400, 30);

            grafico.setFont(new Font("Arial", Font.PLAIN, 16));
            grafico.drawString(conjuntos.get(1), ejeXConjuntoA + diametro / 4, ejeYConjuntoA + diametro + 20);
            grafico.drawString(conjuntos.get(2), ejeXConjuntoB + diametro / 4, ejeYConjuntoB + diametro + 20);
            
            grafico.dispose();

            String nombreImagenCreada = "diagrama_venn_" + idImagenCrear++ + ".png";
            String rutaGuardar = obtenerRutaGuardar();
            if (rutaGuardar != null) {
                File imagenOperacionCreada = new File(rutaGuardar, nombreImagenCreada);
                try {
                    ImageIO.write(imagenConjunto, "png", imagenOperacionCreada);
                    System.out.println("Imagen guardada en: " + imagenOperacionCreada.getAbsolutePath());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("No se pudo determinar la ruta en donde se guaradara la imagen.");
            }        
        }else if(opcion==3){
            BufferedImage imagenConjuntos = new BufferedImage(500, 400, BufferedImage.TYPE_INT_ARGB);
            Graphics2D grafico = imagenConjuntos.createGraphics();

            Color colorUniverso = new Color(240, 148, 255); 
            Color colorConjunto = new Color(144, 238, 144); 

            grafico.setBackground(Color.WHITE);
            grafico.clearRect(0, 0, 500, 400);

            grafico.setColor(colorUniverso);
            grafico.fillRect(50, 50, 400, 300);

            int ejexConjuntoA = 150, ejeYConjuntoA = 125, diametro = 200;
            grafico.setColor(colorConjunto);
            grafico.fillOval(ejexConjuntoA, ejeYConjuntoA, diametro, diametro);

            grafico.setColor(Color.BLACK);
            grafico.drawRect(50, 50, 400, 300);
            grafico.drawOval(ejexConjuntoA, ejeYConjuntoA, diametro, diametro);

            grafico.setColor(Color.BLACK);
            grafico.setFont(new Font("Arial", Font.BOLD, 20));
            grafico.drawString(conjuntos.get(0), 180, 40);
            grafico.drawString("^A", 400, 30);

            grafico.setFont(new Font("Arial", Font.PLAIN, 16));
            grafico.drawString("Universo", 55, 70);
            grafico.drawString(conjuntos.get(1), ejexConjuntoA + diametro / 4, ejeYConjuntoA + diametro + 20);

            grafico.dispose();

            String nombreImagenCreada = "diagrama_venn_" + idImagenCrear++ + ".png";
            String rutaGuardar = obtenerRutaGuardar();
            if (rutaGuardar != null) {
                File imagenOperacionCreada = new File(rutaGuardar, nombreImagenCreada);
                try {
                    ImageIO.write(imagenConjuntos, "png", imagenOperacionCreada);
                    System.out.println("Imagen guardada en: " + imagenOperacionCreada.getAbsolutePath());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("No se pudo determinar la ruta del paquete.");
            }        
        }else{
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

            String nombreOperacionCreada = "diagrama_venn_" + idImagenCrear++ + ".png";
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
        }
    }

    private static String obtenerRutaGuardar() {
        try {
            String ruta = CrearImagen.class.getProtectionDomain().getCodeSource().getLocation().getPath();
            String rutaDecodificada = URLDecoder.decode(ruta, "UTF-8");
            File archivo = new File(rutaDecodificada);
            return archivo.getParent();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

}
