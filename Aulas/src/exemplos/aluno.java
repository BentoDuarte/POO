package exemplos;

public class aluno {
	int RA;
	String nome;
	String curso; 
	
	void MostrarAluno (int RA, String nome, String curso) {
		System.out.println("Informações do aluno:\n" + 
				"RA: " + RA + "\n" +
				"Nome: " + nome + "\n" + 
				"Curso: " + curso + "\n");
	}
}
