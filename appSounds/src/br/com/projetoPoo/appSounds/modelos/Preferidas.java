package br.com.projetoPoo.appSounds.modelos;

public class Preferidas {
    public void inclui(Audio audio) {
        if(audio.getClassificacao() >= 4) {
            System.out.println("Um dos melhores de todos os tempos!");
        } else {
            System.out.println("Salve para curtir depois!");
        }
    }

}
