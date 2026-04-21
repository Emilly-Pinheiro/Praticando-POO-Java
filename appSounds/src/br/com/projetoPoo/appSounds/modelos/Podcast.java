package br.com.projetoPoo.appSounds.modelos;

public class Podcast extends Audio{
    private String apresentador;
    private String descricao;

    public String getApresentador() {
        return apresentador;
    }

    public void setApresentador(String apresentador) {
        this.apresentador = apresentador;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public int getClassificacao(){
        if(this.totalReproducoes > 1500){
            return 5;
        } else if(this.totalReproducoes > 1000 && this.totalReproducoes <= 1500){
            return 4;
        } else if(this.totalReproducoes > 800 && this.totalReproducoes <= 1000){
            return 3;
        } else if(this.totalReproducoes > 500 && this.totalReproducoes <= 800){
            return 2;
        } else {
            return 1;
        }
    }

}
