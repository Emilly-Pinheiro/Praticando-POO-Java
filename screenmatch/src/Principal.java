import br.com.alura.screenmatch.calculos.CalculadoraDeTempo;
import br.com.alura.screenmatch.calculos.FiltroRecomendacao;
import br.com.alura.screenmatch.modelos.Filme; //referencia a classe que está em outro pacote
import br.com.alura.screenmatch.modelos.Serie;
import br.com.alura.screenmatch.modelos.Titulo;


public class Principal {
    static void main() {
        //criando o objeto
        Filme moana = new Filme();
        //atribuindo valores aos seus atributos
        moana.setNome("Moana: Um Mar de Aventuras");
        moana.setAnoDelancamento(2016);
        moana.setDuracaoEmMinutos(107);
        moana.setIncluidoNoPlano(true);

        moana.exibeFichaTecnica();
        moana.avalia(3);
        moana.avalia(4);
        moana.avalia(5);
        moana.avalia(4);
        moana.exibeFichaTecnica();

        Serie b99 = new Serie();
        b99.setNome("Brooklyn 99");
        b99.setAnoDelancamento(2013);
        b99.setAtiva(false);
        b99.setNumeroTemporadas(8);
        b99.setEpsPorTemporada(22);
        b99.setDuracaoPorEpisodios(22);
        for (int i = 1; i<= 1000; i++) {
            b99.avalia(5);
        }
        b99.exibeFichaTecnica();

        Filme piratasDoCaribe = new Filme();
        //atribuindo valores aos seus atributos
        piratasDoCaribe.setNome("Piratas do Caribe: A Maldição do Pérola Negra");
        piratasDoCaribe.setAnoDelancamento(2003);
        piratasDoCaribe.setDuracaoEmMinutos(143);
        piratasDoCaribe.setIncluidoNoPlano(true);

        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.inclui(moana);
        calculadora.inclui(piratasDoCaribe);
        System.out.println(calculadora.getTempoTotalMin());
        System.out.println(calculadora.TempoTotalHora());
        System.out.println(calculadora.TempoFormatado());

        calculadora.setTempoTotalMin(0);

        calculadora.inclui(moana);
        System.out.println(calculadora.TempoFormatado());
        calculadora.inclui(b99);
        System.out.println(calculadora.TempoFormatado());

        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtra(b99);

    }
}
