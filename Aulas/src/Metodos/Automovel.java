package Metodos;

public class Automovel {
	private String cor;
	private double preco;
	private String modelo;
	
	public Automovel() {
		System.out.println("Contrutor padrão da classe automóvel!");
	}
	
	public Automovel(String cor,String modelo, double preco) {
		this.cor = cor;
		this.modelo = modelo;
		this.preco = preco;
	}
	
	public void visualisarAutomovel() {
		System.out.println("Cor:" + this.cor + ", Modelo:" + this.modelo + ", Preco: " + this.preco);
	}
}	
