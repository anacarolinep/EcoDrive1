/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifnmg.aluno.acpa3.ecodrive1;
import java.util.ArrayList;
/**
 *
 * @author PC
 */
//package br.edu.ifnmg.aluno.acpa3.ecodrive1

public class Veiculo {
    private String placa;
    private String modelo;
    private double nivelCombustivel;
    private double distanciaTotalPercorrida;
    private final double CAPACIDADE_MAX = 50;
    private Motorista motorista;
    //private ArrayList<Viagem> viagens;
    private ArrayList<Viagem> viagens = new ArrayList<>();

    
    // GETTERS E SETTERS
    public Motorista getMotorista() {
        return motorista;
    }
    public void setMotorista(Motorista novoMotorista) {
        if (novoMotorista == null) {
            if (this.motorista != null) {
                this.motorista.setVeiculoAtual(null);
            }
            this.motorista = null;
            return;
        }

        if (!novoMotorista.getCategoria().equalsIgnoreCase("D")) {
            System.out.println("ERRO: O motorista " + novoMotorista.getNome()
                    + " nao possui CNH categoria D (Categoria atual: "
                    + novoMotorista.getCategoria() + ").");
            return;
        }

        if (this.motorista != null) {
            System.out.println("Aviso: O motorista " + this.motorista.getNome()
                    + " esta deixando o veiculo.");
            this.motorista.setVeiculoAtual(null);
        }

        this.motorista = novoMotorista;
        this.motorista.setVeiculoAtual(this);

        System.out.println("Sucesso: " + novoMotorista.getNome()
                + " assumiu o comando do " + this.modelo + ".");
    }
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public double getNivelCombustivel() {
        return nivelCombustivel;
    }
    public void setNivelCombustivel(double nivelCombustivel) {
        this.nivelCombustivel = nivelCombustivel;
    }
    public double getDistanciaTotalPercorrida() {
        return distanciaTotalPercorrida;
    }
    public void setDistanciaTotalPercorrida(double distanciaTotalPercorrida) {
        this.distanciaTotalPercorrida = distanciaTotalPercorrida;
    }
    public void registrarViagem(double distanciaKm) {
        if (this.motorista == null) {
            System.out.println("Erro: Nao e possivel viajar sem um motorista cadastrado!");
            return;
        }

        double consumo = distanciaKm / 10.0;

        if (nivelCombustivel >= consumo) {
            nivelCombustivel -= consumo;
            this.distanciaTotalPercorrida += distanciaKm;
            viagens.add(new Viagem(distanciaKm));
            System.out.println("Viagem de " + distanciaKm + " km ");
        } else {
            System.out.println("Combustivel insuficiente!");
            System.out.println("Necessario: " + consumo + " L | Disponivel: " + nivelCombustivel + " L ");
        }
    }
    public void gerarRelatorioViagens() {
    double totalKm = 0;

    System.out.println("====================================");
    System.out.println("     RELATORIO DE VIAGENS");
    System.out.println("====================================");

    if (viagens.isEmpty()) {
        System.out.println("Nenhuma viagem registrada!");
    } else {
        for (int i = 0; i < viagens.size(); i++) {
            Viagem v = viagens.get(i);

            System.out.println("Viagem " + (i + 1));
            System.out.println("Data: " + v.getData());
            System.out.println("Distancia: " + v.getDistanciaKm() + " km");
            System.out.println("------------------------------------");

            totalKm += v.getDistanciaKm();
        }

        System.out.println("Total de km percorridos: " + totalKm + " km");
    }

    System.out.println("====================================");
}
    public void abastecer(double litros) {
        if (litros > 0) {
            nivelCombustivel += litros;

            if (nivelCombustivel > CAPACIDADE_MAX) {
                nivelCombustivel = CAPACIDADE_MAX;
            }
        }
    }
    public void exibirStatus() {
        System.out.println("====================================");
        System.out.println("        STATUS DO VEICULO");
        System.out.println("====================================");
        System.out.println("Placa: " + placa);
        System.out.println("Modelo: " + modelo);

        if (this.motorista != null) {
            System.out.println("Motorista: " + this.motorista.getNome());
            System.out.println("Categoria: " + this.motorista.getCategoria());
        } else {
            System.out.println("Motorista: Nao cadastrado");
        }

        System.out.println("Combustivel: " + String.format("%.2f", nivelCombustivel) + " L");
        System.out.println("Odometro: " + distanciaTotalPercorrida + " km");
        System.out.println("====================================");
    }
    @Override
    public String toString() {
        return "Veiculo{"
                + "placa=" + placa
                + ", modelo=" + modelo
                + ", distanciaTotalPercorrida=" + distanciaTotalPercorrida
                + ", nivelCombustivel=" + nivelCombustivel
                + '}';
    }
}
