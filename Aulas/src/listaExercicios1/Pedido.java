package listaExercicios1;

public class Pedido {
    private int numero;
    private String nomeCliente;
    private String descricao;

    public Pedido(int numero, String nomeCliente) {
        this.numero = numero;
        this.nomeCliente = nomeCliente;
        this.descricao = "";
    }

    public void alterarCliente(String novoCliente) {
        this.nomeCliente = novoCliente;
    }

    public void alterarDescricao(String novaDescricao) {
        this.descricao = novaDescricao;
    }

    public String retornarCliente() {
        return nomeCliente;
    }

    public String retornarDescricao() {
        return descricao;
    }

    public void apresentarPedido() {
        System.out.println("Número do Pedido: " + numero);
        System.out.println("Nome do Cliente: " + nomeCliente);
        System.out.println("Descrição: " + descricao);
    }
}
