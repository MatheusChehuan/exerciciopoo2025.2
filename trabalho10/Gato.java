package trabalho10;

public class Gato extends AnimalEstimacao {
	private String cor;

	public Gato(String nome, int idade, String cor) {
		super(nome, idade);
		this.cor = cor;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	

}
