import java.time.LocalDateTime;

public class Livro {
    private int id;
    private String titulo;
    private Autor autor;
    private boolean disponivel;
    private LocalDateTime dataCadastro;
    private LocalDateTime dataAtualizacao;

    public Livro(int id, String titulo, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
        this.dataCadastro = LocalDateTime.now();
        this.dataAtualizacao = LocalDateTime.now();
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public Autor getAutor() { return autor; }
    public boolean isDisponivel() { return disponivel; }
    public LocalDateTime getDataCadastro() { return dataCadastro;}
    public LocalDateTime getDataAtualizacao() {return dataAtualizacao;}

    
    public void emprestar() {
        this.disponivel = false;
        this.dataAtualizacao = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return id + " - " + titulo + " | Autor: " + autor.getNome() + 
            " | " + (disponivel ? "Disponível" : "Indisponível") +
            " | Cadastrado em: " + dataCadastro +
            " | Última atualização: " + dataAtualizacao;
    }

}
