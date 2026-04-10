/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifnmg.aluno.acpa3.ecodrive1;

/**
 *
 * @author PC
 */
public class Motorista {
    private long cnh;
    private String nome;
    private String categoria;
    private Veiculo veiculoAtual;
    
    // GETTERS E SETTERS
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public long getCnh() {
        return cnh;
    }
    public void setCnh(long cnh) {
        this.cnh = cnh;
    }
     public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public Veiculo getVeiculoAtual() {
        return veiculoAtual;
    }
    public void setVeiculoAtual(Veiculo veiculoAtual) {
        this.veiculoAtual = veiculoAtual;
    }
    public Motorista(String nome, long cnh, String categoria) {
        this.nome = nome;
        this.cnh = cnh;
        this.categoria = categoria;
        this.veiculoAtual = null;
    }

    @Override
    public String toString() {
        return "CNH: " + cnh
                + "\nNome:" + nome
                + "\nVeiculo:" + veiculoAtual
                + "\nCategoria:" + categoria;
    }


}
