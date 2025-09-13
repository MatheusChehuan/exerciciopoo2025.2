package trabalho10;

public class LojaPets {
	private String nomeloja;
	private Animal[] pets;
	private int quantidadeAnimais;

	public LojaPets(String nomeloja, int quantidadeAnimais) {
		super();
		this.nomeloja = nomeloja;
		int capacidadeMaxima = 5;
		this.pets = new Animal[capacidadeMaxima];
		this.quantidadeAnimais = 0;
	}

	public String getNomeloja() {
		return nomeloja;
	}

	public void setNomeloja(String nomeloja) {
		this.nomeloja = nomeloja;
	}

	public Animal[] getPets() {
		return pets;
	}

	public void setPets(Animal[] pets) {
		this.pets = pets;
	}

	public int getQuantidadeAnimais() {
		return quantidadeAnimais;
	}

	public void setQuantidadeAnimais(int quantidadeAnimais) {
		this.quantidadeAnimais = quantidadeAnimais;
	}

	public void adicionarAnimal(AnimalEstimacao animal) throws AnimalException {
		if (quantidadeAnimais >= pets.length) {
			throw new AnimalException("Capacidade Máxima de animais preenchida!");
		}

		pets[quantidadeAnimais] = animal;
		quantidadeAnimais++;
		System.out.println("Animal Adicionado com Sucesso!");
		System.out.println("Nome: " + animal.getNome());

	}

	public void listarAnimais() {
		if (quantidadeAnimais == 0) {
			System.out.println("Nenhum animal disponivel para adoção");
		} else {
			for (int i = 0; i < quantidadeAnimais; i++) {
				System.out.println((i + 1) + ". ");
				pets[i].imprimir();
			}

		}

	}

	public void adotarAnimal(String nome) throws AnimalException {

		int index = 0;
		for (int i = 0; i < pets.length; i++) {
			AnimalEstimacao atual = ((AnimalEstimacao) pets[i]);
			if (atual != null && atual.getNome().equalsIgnoreCase(nome)) {
				index = i;
				break;
			}
		}

		if (index < 0 || index > quantidadeAnimais || quantidadeAnimais == 0) {
			throw new AnimalException("Não há animal para adoção!");
		}
		Animal animalAdotado = pets[index];
		System.out.println("Voce Adotou o(a): ");
		animalAdotado.imprimir();

		for (int i = index; i < quantidadeAnimais - 1; i++) {
			pets[i] = pets[i + 1];

		}

		pets[quantidadeAnimais - 1] = null;
		quantidadeAnimais--;

	}

}
