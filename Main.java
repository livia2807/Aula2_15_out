package RelacaoClasses;

public class Main {

	public static void main(String[] args) {
		Universidade universidade = new Universidade("USP");
		Estudante estudante = new Estudante("João", universidade);
		System.out.println("Estudante: " + estudante.getNome() + "   Universidade: " + universidade.getNome());

	}

}
