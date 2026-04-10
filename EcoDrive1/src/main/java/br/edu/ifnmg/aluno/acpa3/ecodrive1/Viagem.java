/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifnmg.aluno.acpa3.ecodrive1;
import java.time.LocalDate;
/**
 *
 * @author PC
 */
public class Viagem {
    private LocalDate data;
    private double distanciaKm;
    
    public Viagem(double distanciaKm) {
        this.data = LocalDate.now();
        this.distanciaKm = distanciaKm;
    }

    public LocalDate getData() {
        return data;
    }
    public double getDistanciaKm() {
        return distanciaKm;
    }
    @Override
    public String toString() {
        return "Data: " + data + " | Distancia: " + distanciaKm + " km";
    }
}
