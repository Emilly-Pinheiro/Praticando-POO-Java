package br.com.projetoPoo.appSounds.principal;

import br.com.projetoPoo.appSounds.modelos.Musica;

public class Main {
    public static void main(String[] args) {
        Musica musicaX = new Musica();
        musicaX.setTitulo("Cigarra");
        musicaX.setCantor("ANAVITÓRIA");
        musicaX.setAlbum("COR");
        musicaX.setGenero("MPB");

        for (int i = 0; i < 2500; i++) {
            musicaX.reproduz();
        }
        for (int i = 0; i < 1800; i++) {
            musicaX.curte();
        }

        
    }
}
