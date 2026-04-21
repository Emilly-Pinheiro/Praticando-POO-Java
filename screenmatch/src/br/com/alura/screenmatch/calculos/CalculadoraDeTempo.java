package br.com.alura.screenmatch.calculos;
import br.com.alura.screenmatch.modelos.Titulo;

public class CalculadoraDeTempo {
    private int tempoTotalMin;

    public int getTempoTotalMin() {
        return tempoTotalMin;
    }

    public void setTempoTotalMin(int tempoTotalMin) {
        this.tempoTotalMin = tempoTotalMin;
    }

    public void inclui(Titulo t) {
        tempoTotalMin += t.getDuracaoEmMinutos();
    }

    public double TempoTotalHora() {
        return (double) tempoTotalMin / 60;
    }
    public double TempoTotalDias() {
        return ((int)TempoTotalHora()) / 24.0;
    }
    public String TempoFormatado() {
        if (tempoTotalMin <= 1440) {
            return String.format("%d horas, %d minutos", tempoTotalMin / 60, tempoTotalMin % 60);
        } else {
            return String.format("%d dias, %d horas, %d minutos", (int)TempoTotalDias(), (int)TempoTotalHora() % 24, tempoTotalMin % 60);
        }

    }
}
