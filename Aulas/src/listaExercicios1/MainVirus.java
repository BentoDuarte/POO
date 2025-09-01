package listaExercicios1;

public class MainVirus {
    public static void main(String[] args) {
        Virus v1 = new Virus();
        Virus v2 = new Virus("Influenza", 1.5);
        Virus v3 = new Virus("Ebola", 2.3, true);

        System.out.println("Vírus 1:");
        v1.exibirInformacoes();

        System.out.println("Vírus 2:");
        v2.exibirInformacoes();

        System.out.println("Vírus 3:");
        v3.exibirInformacoes();
    }
}