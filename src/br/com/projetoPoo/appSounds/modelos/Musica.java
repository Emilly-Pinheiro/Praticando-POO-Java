package br.com.projetoPoo.appSounds.modelos;

public class Musica extends Audio{
    private String album;
    private String cantor;
    private String genero;

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getCantor() {
        return cantor;
    }

    public void setCantor(String cantor) {
        this.cantor = cantor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public int getClassificacao(){
        if(this.totalCurtidas > 1500){
            return 5;
        } else if(this.totalCurtidas > 1000 && this.totalCurtidas <= 1500){
            return 4;
        } else if(this.totalCurtidas > 800 && this.totalCurtidas <= 1000){
            return 3;
        } else if(this.totalCurtidas > 500 && this.totalCurtidas <= 800){
            return 2;
        } else {
            return 1;
        }
    }
}
