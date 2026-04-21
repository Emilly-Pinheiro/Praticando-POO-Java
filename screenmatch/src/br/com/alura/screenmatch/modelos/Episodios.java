package br.com.alura.screenmatch.modelos;

import br.com.alura.screenmatch.calculos.Classificavel;

public class Episodios implements Classificavel {
    private int numero;
    private String nome;
    private Serie serie;
    private int numeroDeVisualizacoes;

    public int getNumeroDeVisualizacoes() {
        return numeroDeVisualizacoes;
    }

    public void setNumeroDeVisualizacoes(int numeroDeVisualizacoes) {
        this.numeroDeVisualizacoes = numeroDeVisualizacoes;
    }

    public Serie getSerie() {
        return serie;
    }

    public void setSerie(Serie serie) {
        this.serie = serie;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    @Override
    public int getClassificacao() {
        if (numeroDeVisualizacoes > 1000) {
            return 5;
        } else if (numeroDeVisualizacoes > 800 && numeroDeVisualizacoes <= 1000){
            return 4;
        } else if (numeroDeVisualizacoes > 500 && numeroDeVisualizacoes <= 800){
            return 3;
        } else if (numeroDeVisualizacoes > 100 && numeroDeVisualizacoes <= 500){
            return 2;
        } else {
            return 1;
        }
    }
}
