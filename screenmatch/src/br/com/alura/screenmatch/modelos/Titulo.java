package br.com.alura.screenmatch.modelos;

public class Titulo {
    protected String nome;
    protected int anoDelancamento;
    protected boolean incluidoNoPlano;
    protected double mediaNota; //não permite alteração/leitura fora da classe
    protected int totalAvaliacoes;
    protected int somaAvaliacoes;
    protected int duracaoEmMinutos;

    public void exibeFichaTecnica() {
        String fichaTecnica =
                """
                Nome: %s
                Ano de lancamento: %d
                Duração em minutos: %d
                Nota do público: %.1f / 5,0
                Número de avaliações: %d
                """.formatted(nome, anoDelancamento, duracaoEmMinutos, mediaNota, totalAvaliacoes);
        System.out.println(fichaTecnica);
        if (incluidoNoPlano) {
            System.out.println("Incluído no plano\n");
        } else {
            System.out.println("Não incluso no plano\n");
        }
    }

    public void avalia(int nota) {
        somaAvaliacoes += nota;
        totalAvaliacoes++;
        mediaNota = (double) somaAvaliacoes / totalAvaliacoes;
    }

    //Devolve o valor do atributo que está definido como private
    //Ajuda no encapsulamento
    public String getNome() {
        return nome;
    }

    //Permite que outra classe consiga alterar o valor de um atributo privado.
    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAnoDelancamento() {
        return anoDelancamento;
    }

    public void setAnoDelancamento(int anoDelancamento) {
        this.anoDelancamento = anoDelancamento;
    }

    public boolean isIncluidoNoPlano() {
        return incluidoNoPlano;
    }

    public void setIncluidoNoPlano(boolean incluidoNoPlano) {
        this.incluidoNoPlano = incluidoNoPlano;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public double getMediaNota() {
        return mediaNota;
    }

    public int getTotalAvaliacoes(){
        return totalAvaliacoes;
    }

    /*
    Em Java, os modificadores de acesso são palavras-chave que definem o nível de visibilidade de classes,
    atributos e métodos, sendo que eles ajudam a garantir a segurança e encapsulamento do código.
    Existem quatro tipos de modificadores de acesso em Java:
    public: Uma classe, atributo ou metodo declarado como public pode ser acessado por qualquer classe em qualquer pacote
    protected:
    private: Uma classe, atributo ou metodo declarado como private só pode ser acessado dentro da própria classe.
    Ou seja, ele possui visibilidade restrita e não pode ser utilizado por outras classes.
    default (também conhecido como package-private): Quando nenhum modificador de acesso é especificado, a classe, atributo ou metodo
    pode ser acessado apenas pelas classes que estão no mesmo pacote.
    */

}
