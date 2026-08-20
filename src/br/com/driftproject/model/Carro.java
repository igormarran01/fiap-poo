package br.com.driftproject.model;

public class Carro {
    public String modelo;
    public int ano;
    public String cor;
    public double nivelCombustivel;

    public Carro(String modelo, int ano, String cor) {
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
        this.nivelCombustivel = 0.0;
    }

    public void abastecer(double litros) {
        if (litros <= 0) {
            System.out.println("Erro: O valor de abastecimento deve ser maior que zero.");
            return;
        }
        this.nivelCombustivel += litros;
        System.out.println(modelo + " abastecido. Nível atual: " + this.nivelCombustivel + "L");
    }

    public void andar(double litrosGastos) {
        if (litrosGastos <= 0) {
            System.out.println("Erro: Valor de combustível gasto inválido.");
            return;
        }
        if (this.nivelCombustivel < litrosGastos) {
            System.out.println("Erro: Combustível insuficiente para essa manobra de drift.");
            return;
        }
        this.nivelCombustivel -= litrosGastos;
        System.out.println(modelo + " derrapou! Combustível restante: " + this.nivelCombustivel + "L");
    }
}