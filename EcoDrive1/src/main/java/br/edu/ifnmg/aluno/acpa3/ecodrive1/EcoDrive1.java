/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.edu.ifnmg.aluno.acpa3.ecodrive1;

/**
 *
 * @author PC
 */
public class EcoDrive1 {

    public static void main(String[] args) {

        Motorista m1 = new Motorista("Ana Caroline", 456789, "B");
        Motorista m2 = new Motorista("Luis Henrique", 568091, "D");

        Veiculo carro = new Veiculo();
        carro.setPlaca("BRA-5A75");
        carro.setModelo("Fusca");
        carro.abastecer(20);

        System.out.println("\n--- Motorista A ---");
        carro.setMotorista(m1);

        System.out.println("\n--- Motorista B ---");
        carro.setMotorista(m2);

        System.out.println("\n--- Viagens ---");
        carro.registrarViagem(20);
        carro.registrarViagem(50);
        carro.registrarViagem(15);

        System.out.println("\n--- Viagem Extra ---");
        carro.registrarViagem(200); 

        System.out.println();
        carro.exibirStatus();

        System.out.println();
        carro.gerarRelatorioViagens();
    }   
}
