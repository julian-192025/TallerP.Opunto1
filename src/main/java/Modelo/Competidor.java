package Modelo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author eljul
 */

public class Competidor {
    private String nombre_competidor;
    private String pais;
    private int edad;
    private int ranking;
    private int posicion_mundial;
    private double peso;
    private int puntos_acomulados;
    private double estatura;

    public double getEstatura() {
        return estatura;
    }

    public void setEstatura(double estatura) {
        this.estatura = estatura;
    }


    public String getNombre_competidor() {
        return nombre_competidor;
    }

    public void setNombre_competidor(String nombre_competidor) {
        this.nombre_competidor = nombre_competidor;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getRanking() {
        return ranking;
    }

    public void setRanking(int ranking) {
        this.ranking = ranking;
    }

    public int getPosicion_mundial() {
        return posicion_mundial;
    }

    public void setPosicion_mundial(int posicion_mundial) {
        this.posicion_mundial = posicion_mundial;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getPuntos_acomulados() {
        return puntos_acomulados;
    }

    public void setPuntos_acomulados(int puntos_acomulados) {
        this.puntos_acomulados = puntos_acomulados;
    }

    public Competidor(String nombre_competidor, String pais, int edad, int ranking, int posicion_mundial, double peso, int puntos_acomulados, double estatura) {
        this.nombre_competidor = nombre_competidor;
        this.pais = pais;
        this.edad = edad;
        this.ranking = ranking;
        this.posicion_mundial = posicion_mundial;
        this.peso = peso;
        this.puntos_acomulados = puntos_acomulados;
        this.estatura = estatura;
    }

    
}

     
