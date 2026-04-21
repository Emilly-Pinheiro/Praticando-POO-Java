package br.com.alura.screenmatch.modelos;

import br.com.alura.screenmatch.calculos.Classificavel;

public class Serie extends Titulo implements Classificavel {
    private int numeroTemporadas;
    private int epsPorTemporada;
    private boolean ativa;
    private int duracaoPorEpisodios;

    public int getNumeroTemporadas() {
        return numeroTemporadas;
    }

    public void setNumeroTemporadas(int numeroTemporadas) {
        this.numeroTemporadas = numeroTemporadas;
    }

    public int getEpsPorTemporada() {
        return epsPorTemporada;
    }

    public void setEpsPorTemporada(int epsPorTemporada) {
        this.epsPorTemporada = epsPorTemporada;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public int getDuracaoPorEpisodios() {
        return duracaoPorEpisodios;
    }

    public void setDuracaoPorEpisodios(int duracaoPorEpisodios) {
        this.duracaoPorEpisodios = duracaoPorEpisodios;
    }

    @Override
    public int getDuracaoEmMinutos() {
        return numeroTemporadas * epsPorTemporada * duracaoPorEpisodios;
    }

    @Override
    public int getClassificacao() {
        return (int) getMediaNota();
    }
}
