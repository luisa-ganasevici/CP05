package br.com.fiap.biblioteca.model;

public class Livro {
    private Long id;
    private String titulo;
    private String autor;
    private String isbn;
    private Integer anoPublicacao;
    private String editora;
    private boolean disponivel;

    public Livro() {}

    public Livro(Long id, String titulo, String autor, String isbn, Integer anoPublicacao, String editora, boolean disponivel) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.editora = editora;
        this.disponivel = disponivel;
    }

    public Livro(String titulo, String autor, String isbn, Integer anoPublicacao, String editora, boolean disponivel) {
        this(null, titulo, autor, isbn, anoPublicacao, editora, disponivel);
    }

    // getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public Integer getAnoPublicacao() { return anoPublicacao; }
    public void setAnoPublicacao(Integer anoPublicacao) { this.anoPublicacao = anoPublicacao; }
    public String getEditora() { return editora; }
    public void setEditora(String editora) { this.editora = editora; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        return String.format("Livro[id=%s, titulo='%s', autor='%s', isbn='%s', ano=%s, editora='%s', disponivel=%s]",
                id, titulo, autor, isbn, anoPublicacao, editora, disponivel ? "Sim" : "Nao");
    }
}
