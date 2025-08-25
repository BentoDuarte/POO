package exemplos;

public class mainMagia {

	public static void main(String[] args) {
		Magia magia1 = new Magia();
		
		magia1.nome = "bola de fogo";
		magia1.efeito = "Queimando";
		magia1.tempoEspera = 7;
		magia1.custoMana = 120;
		
		System.out.println("Nome: " + magia1.nome);
		System.out.println("Efeito: " + magia1.efeito);
		System.out.println("Tempo de Espera: " + magia1.tempoEspera);
		System.out.println("Custo de Mana: " + magia1.custoMana);
		 
		magia1.aplicarEfeitos();
		magia1.gastarMana();

	}

}
