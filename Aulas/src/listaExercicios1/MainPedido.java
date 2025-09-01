package listaExercicios1;

public class MainPedido {
    public static void main(String[] args) {
        Pedido pedido1 = new Pedido(101, "João Silva");

        pedido1.alterarDescricao("Pedido de 3 camisetas tamanho M.");

        pedido1.apresentarPedido();

        pedido1.alterarCliente("Ednaldo Pereira");

        System.out.println("\nApós alteração:");
        pedido1.apresentarPedido();
    }
}
