package exemplos;

public class garrafa {
	float conteudo;
	boolean status;
	
	void aberta(boolean status) {
		if(status == true) {
			System.out.println("A garrafa foi aberta\n");
			System.out.println("o conteúdo da garrafa é" + conteudo);
		} else {
			System.out.println("A garrafa está fechada\n");
			System.out.println("A garrafa ainda está cheia");
		}
	}

}
