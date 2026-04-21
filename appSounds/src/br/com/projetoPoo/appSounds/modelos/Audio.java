package br.com.projetoPoo.appSounds.modelos;

public class Audio {
    protected String titulo;
    protected int totalReproducoes;
    protected  int totalCurtidas;
    protected int classificacao;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getTotalReproducoes() {
        return totalReproducoes;
    }

    public int getTotalCurtidas() {
        return totalCurtidas;
    }

    public int getClassificacao() {
        return classificacao;
    }

    public void curte() {
        this.totalCurtidas++;
    }
    public void reproduz() {
        this.totalReproducoes++;
    }
}
