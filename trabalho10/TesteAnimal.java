package trabalho10;

import java.util.Scanner;

public class TesteAnimal {

    public static void main(String[] args) {
        LojaPets loja1 = new LojaPets("Wpetz", 5);
        int menu = 0;
        String confirma = "N";
        Scanner sc = new Scanner(System.in);

        try {
            loja1.adicionarAnimal(new Gato("Fritz", 5, "Branco"));
            loja1.adicionarAnimal(new Cachorro("Pluto", 10, "Vira-Lata"));
            loja1.adicionarAnimal(new Gato("Skuny", 10, "Preto"));
            loja1.adicionarAnimal(new Cachorro("Lassie", 9, "Poodle"));
            loja1.adicionarAnimal(new Cachorro("Suzie", 7, "Vira-Lata"));
            // loja1.adicionarAnimal(new Gato("Hexen ", 2, "Cinza"));

            System.out.println("Bem-vindo à nossa loja! " + loja1.getNomeloja());

            do {
                System.out.println("1 - Lista de pets:");
                System.out.println("2 - Escolha um pet para adoção:");
                System.out.println("3 - Sair");

                menu = sc.nextInt();

                switch (menu) {

                    case 1:
                        loja1.listarAnimais();
                        System.out.println("Deseja voltar a escolher outro animal? (s/n)");
                        confirma = sc.next();

                        if (confirma.equalsIgnoreCase("s")) {
                            System.out.println("Funcionou");
                        }
                        break;

                    case 2:
                        try {
                            System.out.println("Digite o nome do Pet que deseja adotar: ");
                            String atual = sc.next();
                            loja1.adotarAnimal(atual);
                        } catch (AnimalException e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 3:
                        System.out.println("Programa Fechado!");
                        break;

                    default:
                        System.out.println("Opção inválida, tente novamente.");
                        break;
                }

            } while (menu != 3);

        } catch (AnimalException e) {
            System.out.println(e.getMessage());
        }

    }

}
