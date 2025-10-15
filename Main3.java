package RelacaoClasses;

public class Main3 {

	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa("Anna", 130);
		Coracao coracao = new Coracao(170);

		System.out.println("Batimentos de Anna: " + pessoa.getCoracao() + " Batimentos acima de:  "
				+ coracao.getBatimentos() + " Fora do normal");

	}

}
