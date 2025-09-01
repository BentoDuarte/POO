package listaExercicios1;

public class Virus {
    private String nome;
    private double taxaTransmissao;
    private boolean ehMortal;

    public Virus() {
        this.nome = "Desconhecido";
        this.taxaTransmissao = 0.0;
        this.ehMortal = false;
    }

    public Virus(String nome, double taxaTransmissao) {
        this.nome = nome;
        this.taxaTransmissao = taxaTransmissao;
        this.ehMortal = false;
    }

    public Virus(String nome, double taxaTransmissao, boolean ehMortal) {
        this.nome = nome;
        this.taxaTransmissao = taxaTransmissao;
        this.ehMortal = ehMortal;
    }

    public void exibirInformacoes() {
        System.out.println("Nome do vírus: " + nome);
        System.out.println("Taxa de transmissão: " + taxaTransmissao);
        System.out.println("É mortal? " + (ehMortal ? "Sim" : "Não"));
        System.out.println();
    }
}