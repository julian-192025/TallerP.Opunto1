/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Competencia;
import Modelo.Competidor;

/**
 *
 * @author eljul
 */
public class Controladorcompetencia {

    private final Competencia manager;

    public Controladorcompetencia(Competencia manager) {
        this.manager = manager;

    }

    // Wrappers para la Vista
    public boolean crearEquipo(String nombreEquipo, String pais) {
        return manager.registrarEquipo(nombreEquipo, pais);
    }

    public boolean inscribirCiclista(String nombreEquipo, Competidor c) {
        return manager.inscribirCompetidor(nombreEquipo, c);
    }

    public boolean sumarPuntos(String nombreCompetidor, int puntos) {
        return manager.adicionarPuntosACompetidor(nombreCompetidor, puntos);
    }

    public String verRankingCompetidoresTop(int n) {
        return manager.reporteRankingCompetidoresTopN(n);
    }

    public String verRankingEquipos() {
        return manager.reporteRankingEquipos();
    }

    public String resumen() {
        return manager.resumenEvento();
    }
}
