import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        // Criando alguns autores e livros pré-cadastrados
        Autor autor1 = new Autor(1, "George Orwell", LocalDate.of(1903, 6, 25));
        Autor autor2 = new Autor(2, "Machado de Assis", LocalDate.of(1839, 6, 21));

        biblioteca.adicionarAutor(autor1);
        biblioteca.adicionarAutor(autor2);

        biblioteca.adicionarLivro(new Livro(1, "A Revolução dos Bichos", autor1));
        biblioteca.adicionarLivro(new Livro(2, "1984", autor1));
        biblioteca.adicionarLivro(new Livro(3, "Dom Casmurro", autor2));

        while (true) {
            System.out.println("\nGostaria de ver os livros disponíveis? (SIM/NAO)");
            String resposta = sc.nextLine().trim().toUpperCase();

            if (resposta.equals("SIM")) {
                biblioteca.listarLivrosDisponiveis();

                System.out.print("\nDigite o ID do livro que deseja emprestar: ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Digite seu nome: ");
                String nome = sc.nextLine();

                biblioteca.emprestarLivro(nome, id);

            } else if (resposta.equals("NAO")) {
                System.out.println("\nSistema encerrado. Obrigado por utilizar a biblioteca!");
                break;
            } else {
                System.out.println("Resposta inválida, digite SIM ou NAO.");
            }
        }

        sc.close();
    }
}