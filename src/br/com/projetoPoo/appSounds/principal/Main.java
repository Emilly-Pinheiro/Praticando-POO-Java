package br.com.projetoPoo.appSounds.principal;

import br.com.projetoPoo.appSounds.modelos.Musica;
import br.com.projetoPoo.appSounds.modelos.Podcast;
import br.com.projetoPoo.appSounds.modelos.Preferidas;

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

        Podcast podcastx = new Podcast();
        podcastx.setTitulo("BolhaDev");
        podcastx.setApresentador("Marcos Mendes");

        for (int i = 0; i < 700; i++) {
            podcastx.reproduz();
        }
        for (int i = 0; i < 600; i++) {
            podcastx.curte();
        }

        Preferidas preferidas = new Preferidas();
        preferidas.inclui(musicaX);
        preferidas.inclui(podcastx);
        
    }
}
