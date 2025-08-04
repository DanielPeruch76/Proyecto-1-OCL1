/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Reporte;

import java.util.ArrayList;

/**
 *
 * @author danie
 */
public class ArchivoJson {
    private String nombreOperacion;
    private String conjuntoSimplificado;
    private ArrayList<String> leyesUtilizadas;

    public ArchivoJson(String nombreOperacion, String conjuntoSimplificado, ArrayList<String> leyesUtilizadas) {
        this.nombreOperacion = nombreOperacion;
        this.conjuntoSimplificado = conjuntoSimplificado;
        this.leyesUtilizadas = leyesUtilizadas;
    }

    public String getNombreOperacion() {
        return nombreOperacion;
    }

    public String getConjuntoSimplificado() {
        return conjuntoSimplificado;
    }

    public ArrayList<String> getLeyesUtilizadas() {
        return leyesUtilizadas;
    }

    public void setNombreOperacion(String nombreOperacion) {
        this.nombreOperacion = nombreOperacion;
    }

    public void setConjuntoSimplificado(String conjuntoSimplificado) {
        this.conjuntoSimplificado = conjuntoSimplificado;
    }

    public void setLeyesUtilizadas(ArrayList<String> leyesUtilizadas) {
        this.leyesUtilizadas = leyesUtilizadas;
    }
    
}
