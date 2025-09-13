package trabalho10;

public abstract class AnimalEstimacao implements Animal {
	private String nome;
	private int idade;
	
	public AnimalEstimacao(String nome, int idade) {
		super();
		this.nome = nome;
		this.idade = idade;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}
	
	public void imprimir() {
		System.out.println("Nome: " + nome + " Idade: " + idade);
	}
	
	}
	
	


