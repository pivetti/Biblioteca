import java.time.LocalDateTime;

public class Emprestimo {
    private String nomeUsuario;
    private Livro livro;
    private LocalDateTime dataEmprestimo;

    public Emprestimo(String nomeUsuario, Livro livro) {
        this.nomeUsuario = nomeUsuario;
        this.livro = livro;
        this.dataEmprestimo = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Livro: " + livro.getTitulo() + " | Usuário: " + nomeUsuario +
               " | Data: " + dataEmprestimo;
    }
}
