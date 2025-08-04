/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ManejoGlobal;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.Area;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Stack;

/**
 *
 * @author danie
 */
public class ContruccionConjuntos {
    
        public BufferedImage imagenGraficadaFinal;

        public void generarConjuntosOpcion1(String entrada, Area conjuntoA, ArrayList<String> nombreConjuntos,String nombreOperacion,String cadenaOperacion){
            
            imagenGraficadaFinal = new BufferedImage(500, 400, BufferedImage.TYPE_INT_ARGB);
            Graphics2D grafico = imagenGraficadaFinal.createGraphics();
            Area universo = new Area(new Rectangle(0, 0, 500, 400));
            grafico.setColor(Color.LIGHT_GRAY);
            grafico.fill(universo);
            grafico.setColor(Color.WHITE);
            grafico.fill(conjuntoA);
            grafico.setColor(Color.BLACK);
            grafico.draw(conjuntoA);
            grafico.setColor(Color.BLACK);
            grafico.setFont(new Font("Arial", Font.BOLD, 20));
            grafico.drawString(nombreOperacion, 50, 30);
            grafico.drawString(cadenaOperacion, 250, 30);
            grafico.setFont(new Font("Arial", Font.PLAIN, 16));
            grafico.drawString(nombreConjuntos.get(0),50, 220);
            grafico.dispose();
        
        }
        public void generarConjuntosOpcionSolo(String entrada, Area conjuntoA, ArrayList<String> nombreConjuntos,String nombreOperacion,String cadenaOperacion){
            
            imagenGraficadaFinal = new BufferedImage(500, 400, BufferedImage.TYPE_INT_ARGB);
            Graphics2D grafico = imagenGraficadaFinal.createGraphics();
            Area universo = new Area(new Rectangle(0, 0, 500, 400));
            grafico.setColor(Color.WHITE);
            grafico.fill(universo);
            grafico.setColor(Color.ORANGE);
            grafico.fill(conjuntoA);
            grafico.setColor(Color.BLACK);
            grafico.draw(conjuntoA);
            grafico.setColor(Color.BLACK);
            grafico.setFont(new Font("Arial", Font.BOLD, 20));
            grafico.drawString(nombreOperacion, 50, 30);
            grafico.drawString(cadenaOperacion, 250, 30);
            grafico.setFont(new Font("Arial", Font.PLAIN, 16));
            grafico.drawString(nombreConjuntos.get(0),50, 220);
            grafico.dispose();
        
        }
        public void generarCOnjuntosOpcion2(String entrada, Area conjuntoA, Area conjuntoB,ArrayList<String> nombreConjuntos,String nombreOperacion, String cadenaOperacion) {
  
            imagenGraficadaFinal = new BufferedImage(500, 400, BufferedImage.TYPE_INT_ARGB);
            Graphics2D grafico = imagenGraficadaFinal.createGraphics();

            Stack<Area> ordenGraficacion = new Stack<>();

            Color colorUnion = Color.BLUE;
            Color colorInterseccion = Color.PINK;
            Color colorDiferencia = Color.ORANGE;
            Color colorComplemento = Color.MAGENTA;

            Area universo = new Area(new Rectangle(0, 0, 500, 400));

            for (int i = entrada.length() - 1; i >= 0; i--) {
                char token = entrada.charAt(i);

                BufferedImage imagenProceso = new BufferedImage(500, 400, BufferedImage.TYPE_INT_ARGB);
                Graphics2D graficoProceso = imagenProceso.createGraphics();

                graficoProceso.setColor(Color.WHITE);
                graficoProceso.fill(universo);

                switch (token) {
                    case 'A':
                        ordenGraficacion.push(new Area(conjuntoA));
                        break;
                    case 'B':
                        ordenGraficacion.push(new Area(conjuntoB));
                        break;
                    case 'U': 
                        if (ordenGraficacion.size() >= 2) {
                            Area conjuntoUnionB = ordenGraficacion.pop();
                            Area conjuntoUnionA = ordenGraficacion.pop();
                            conjuntoUnionA.add(conjuntoUnionB);
                            ordenGraficacion.push(conjuntoUnionA);
                            graficoProceso.setColor(colorUnion);
                            graficoProceso.fill(conjuntoUnionA);
                        }
                        break;
                    case '&': 
                        if (ordenGraficacion.size() >= 2) {
                            Area conjutnoInterseccionB = ordenGraficacion.pop();
                            Area conjuntoInterseccionA = ordenGraficacion.pop();
                            conjuntoInterseccionA.intersect(conjutnoInterseccionB);
                            ordenGraficacion.push(conjuntoInterseccionA);
                            graficoProceso.setColor(colorInterseccion);
                            graficoProceso.fill(conjuntoInterseccionA);
                        }
                        break;
                    case '-': 
                        if (ordenGraficacion.size() >= 2) {
                            Area conjuntoDiferenciaB = ordenGraficacion.pop();
                            Area conjuntoDiferenciaA = ordenGraficacion.pop();
                            conjuntoDiferenciaB.subtract(conjuntoDiferenciaA);
                            ordenGraficacion.push(conjuntoDiferenciaB);
                            graficoProceso.setColor(colorDiferencia);
                            graficoProceso.fill(conjuntoDiferenciaB);
                        }
                        break;
                    case '^': 
                        if (ordenGraficacion.size() >= 1) {
                            Area conjuntoComplementoA = ordenGraficacion.pop();
                            Area areaComplemento = new Area(universo);
                            areaComplemento.subtract(conjuntoComplementoA);
                            ordenGraficacion.push(areaComplemento);
                            graficoProceso.setColor(colorComplemento);
                            graficoProceso.fill(areaComplemento);
                        }
                        break;
                }
                
                graficoProceso.setColor(Color.BLACK);
                graficoProceso.draw(conjuntoA);
                graficoProceso.draw(conjuntoB);

                grafico.drawImage(imagenProceso, 0, 0, null);

                graficoProceso.dispose();
            }
            grafico.setColor(Color.BLACK);
            grafico.setFont(new Font("Arial", Font.BOLD, 20));
            grafico.drawString(nombreOperacion, 50, 30);
            grafico.drawString(cadenaOperacion, 250, 30);
            
            grafico.setFont(new Font("Arial", Font.PLAIN, 16));
            grafico.drawString(nombreConjuntos.get(0),50, 220);
            grafico.drawString(nombreConjuntos.get(1), 410, 220);
            
            grafico.dispose();
        }
        
        
        public void generarConjuntosOpcion3(String entrada, Area conjuntoA, Area conjuntoB, Area conjuntoC,ArrayList<String> nombreConjuntos,String nombreOperacion,String cadenaOperacion) {
            
            imagenGraficadaFinal = new BufferedImage(500, 400, BufferedImage.TYPE_INT_ARGB);
            Graphics2D grafico = imagenGraficadaFinal.createGraphics();

            Stack<Area> ordenGraficacion = new Stack<>();

            Color colorUnion = Color.BLUE;
            Color colorInterseccion = Color.PINK;
            Color colorDiferencia = Color.ORANGE;
            Color colorComplemento = Color.MAGENTA;

            Area universo = new Area(new Rectangle(0, 0, 500, 400));

            for (int i = entrada.length() - 1; i >= 0; i--) {
                char token = entrada.charAt(i);

                BufferedImage imagenProceso = new BufferedImage(500, 400, BufferedImage.TYPE_INT_ARGB);
                Graphics2D graficoProceso = imagenProceso.createGraphics();

                graficoProceso.setColor(Color.WHITE);
                graficoProceso.fill(universo);

                switch (token) {
                    case 'A':
                        ordenGraficacion.push(new Area(conjuntoA));
                        break;
                    case 'B':
                        ordenGraficacion.push(new Area(conjuntoB));
                        break;
                    case 'C':
                        ordenGraficacion.push(new Area(conjuntoC));
                        break;
                    case 'U': 
                        if (ordenGraficacion.size() >= 2) {
                            Area conjuntoUnionB = ordenGraficacion.pop();
                            Area conjuntoUnionA = ordenGraficacion.pop();
                            conjuntoUnionA.add(conjuntoUnionB);
                            ordenGraficacion.push(conjuntoUnionA);
                            graficoProceso.setColor(colorUnion);
                            graficoProceso.fill(conjuntoUnionA);
                        }
                        break;
                    case '&': 
                        if (ordenGraficacion.size() >= 2) {
                            Area conjuntoInterseccionB = ordenGraficacion.pop();
                            Area conjuntoInterseccionA = ordenGraficacion.pop();
                            conjuntoInterseccionA.intersect(conjuntoInterseccionB);
                            ordenGraficacion.push(conjuntoInterseccionA);
                            graficoProceso.setColor(colorInterseccion);
                            graficoProceso.fill(conjuntoInterseccionA);
                        }
                        break;
                    case '-': 
                        if (ordenGraficacion.size() >= 2) {
                            Area conjuntoDiferenciaB = ordenGraficacion.pop();
                            Area conjuntoDiferenciaA = ordenGraficacion.pop();
                            conjuntoDiferenciaA.subtract(conjuntoDiferenciaB);
                            ordenGraficacion.push(conjuntoDiferenciaA);
                            graficoProceso.setColor(colorDiferencia);
                            graficoProceso.fill(conjuntoDiferenciaA);
                        }
                        break;
                    case '^': 
                        if (ordenGraficacion.size() >= 1) {
                            Area conjuntoComplementoA = ordenGraficacion.pop();
                            Area areaComplemento = new Area(universo);
                            areaComplemento.subtract(conjuntoComplementoA);
                            ordenGraficacion.push(areaComplemento);
                            graficoProceso.setColor(colorComplemento);
                            graficoProceso.fill(areaComplemento);
                        }
                        break;
                }

                graficoProceso.setColor(Color.BLACK);
                graficoProceso.draw(conjuntoA);
                graficoProceso.draw(conjuntoB);
                graficoProceso.draw(conjuntoC);

                grafico.drawImage(imagenProceso, 0, 0, null);

                graficoProceso.dispose();
            }
            grafico.setColor(Color.BLACK);
            grafico.setFont(new Font("Arial", Font.BOLD, 20));
            grafico.drawString(nombreOperacion, 50, 30);
            grafico.drawString(cadenaOperacion, 250, 30);
            
            grafico.setFont(new Font("Arial", Font.PLAIN, 16));
            grafico.drawString(nombreConjuntos.get(0),50, 220);
            grafico.drawString(nombreConjuntos.get(1), 410, 220);
            grafico.drawString(nombreConjuntos.get(2), 330,370);
            
            grafico.dispose();
        }
        
        public void generarConjuntosOpcion4(String entrada, Area conjuntoA, Area conjuntoB, Area conjuntoC, Area conjuntoD,ArrayList<String> nombreConjuntos,String nombreOperacion, String cadenaOperacion) {
            
            imagenGraficadaFinal = new BufferedImage(500, 400, BufferedImage.TYPE_INT_ARGB);
            Graphics2D grafico = imagenGraficadaFinal.createGraphics();

            Stack<Area> ordenGraficacion = new Stack<>();

            Color colorUnion = Color.BLACK;
            Color colorInterseccion = Color.PINK;
            Color colorDiferencia = Color.ORANGE;
            Color colorComplemento = Color.MAGENTA;

            Area universo = new Area(new Rectangle(0, 0, 500, 400));

            for (int i = entrada.length() - 1; i >= 0; i--) {
                char token = entrada.charAt(i);

                BufferedImage imagenProceso = new BufferedImage(500, 400, BufferedImage.TYPE_INT_ARGB);
                Graphics2D graficoProceso = imagenProceso.createGraphics();

                graficoProceso.setColor(Color.WHITE);
                graficoProceso.fill(universo);

                switch (token) {
                    case 'A':
                        ordenGraficacion.push(new Area(conjuntoA));
                        break;
                    case 'B':
                        ordenGraficacion.push(new Area(conjuntoB));
                        break;
                    case 'C':
                        ordenGraficacion.push(new Area(conjuntoC));
                        break;
                    case 'D':
                        ordenGraficacion.push(new Area(conjuntoD));
                        break;
                    case 'U': 
                        if (ordenGraficacion.size() >= 2) {
                            Area conjuntoUnionB = ordenGraficacion.pop();
                            Area conjutoUnionA = ordenGraficacion.pop();
                            conjutoUnionA.add(conjuntoUnionB);
                            ordenGraficacion.push(conjutoUnionA);
                            graficoProceso.setColor(colorUnion);
                            graficoProceso.fill(conjutoUnionA);
                        }
                        break;
                    case '&': 
                        if (ordenGraficacion.size() >= 2) {
                            Area conjuntoInterseccionB = ordenGraficacion.pop();
                            Area conjuntoInterseccionA = ordenGraficacion.pop();
                            conjuntoInterseccionA.intersect(conjuntoInterseccionB);
                            ordenGraficacion.push(conjuntoInterseccionA);
                            graficoProceso.setColor(colorInterseccion);
                            graficoProceso.fill(conjuntoInterseccionA);
                        }
                        break;
                    case '-': 
                        if (ordenGraficacion.size() >= 2) {
                            Area conjuntoDiferenciaB = ordenGraficacion.pop();
                            Area conjuntoDiferenciaA = ordenGraficacion.pop();
                            conjuntoDiferenciaA.subtract(conjuntoDiferenciaB);
                            ordenGraficacion.push(conjuntoDiferenciaA);
                            graficoProceso.setColor(colorDiferencia);
                            graficoProceso.fill(conjuntoDiferenciaA);
                        }
                        break;
                    case '^': 
                        if (ordenGraficacion.size() >= 1) {
                            Area conjuntoComplementoA = ordenGraficacion.pop();
                            Area areaComplemento = new Area(universo);
                            areaComplemento.subtract(conjuntoComplementoA);
                            ordenGraficacion.push(areaComplemento);
                            graficoProceso.setColor(colorComplemento);
                            graficoProceso.fill(areaComplemento);
                        }
                        break;
                }

                graficoProceso.setColor(Color.BLACK);
                graficoProceso.draw(conjuntoA);
                graficoProceso.draw(conjuntoB);
                graficoProceso.draw(conjuntoC);
                graficoProceso.draw(conjuntoD);
                
                grafico.drawImage(imagenProceso, 0, 0, null);
                graficoProceso.dispose();
                
            }
            grafico.setColor(Color.BLACK);
            grafico.setFont(new Font("Arial", Font.BOLD, 20));
            grafico.drawString(nombreOperacion, 50, 30);
            grafico.drawString(cadenaOperacion, 250, 30);
            
            grafico.setFont(new Font("Arial", Font.PLAIN, 16));
            grafico.drawString(nombreConjuntos.get(0),50, 220);
            grafico.drawString(nombreConjuntos.get(1), 410, 220);
            grafico.drawString(nombreConjuntos.get(2), 220, 40);
            grafico.drawString(nombreConjuntos.get(3), 220,370);
            
            grafico.dispose();
        }   
}
