import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public void adicionarAutor(Autor autor) {
        autores.add(autor);
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void listarLivrosDisponiveis() {
        System.out.println("\n--- Livros Disponíveis ---");
        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                System.out.println(livro);
            }
        }
    }

    public Livro buscarLivroPorId(int id) {
        for (Livro livro : livros) {
            if (livro.getId() == id) {
                return livro;
            }
        }
        return null;
    }

    public void emprestarLivro(String nomeUsuario, int idLivro) {
        Livro livro = buscarLivroPorId(idLivro);
        if (livro != null && livro.isDisponivel()) {
            livro.emprestar();
            Emprestimo emprestimo = new Emprestimo(nomeUsuario, livro);
            emprestimos.add(emprestimo);
            System.out.println("\nLivro emprestado com sucesso para " + nomeUsuario + "!");
        } else {
            System.out.println("\nLivro não disponível ou inexistente.");
        }
    }
}
