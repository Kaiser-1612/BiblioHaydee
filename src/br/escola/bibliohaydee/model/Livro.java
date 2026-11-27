package br.escola.bibliohaydee.model;

public class Livro {
    private String titulo;
    private long isbn;
    private Autor autor;
    private int anoDePublicacao;
    private String genero;
    private boolean disponibilidade;

    public Livro(String tituloLivro, long isbnId, Autor autorLivro, int anoDePublicacaoLivro, String generoLivro) {

        titulo = tituloLivro;
        isbn = isbnId;
        autor = autorLivro;
        anoDePublicacao = anoDePublicacaoLivro;
        genero = generoLivro;
        disponibilidade = true;
    }

    public Livro(String tituloLivro, long isbnId, Autor autorLivro, int anoDePublicacaoLivro){
        this(tituloLivro, isbnId, autorLivro, anoDePublicacaoLivro,"Não informado");
    }

    public boolean emprestar() {
        if (!disponibilidade) {
            return false;
        }
        disponibilidade = false;
        return true;
    }

    public boolean estaDisponivel() {
        return disponibilidade;
    }

    public String getTitulo() {
        return titulo;
    }

    public long getIsbn() {
        return isbn;
    }

    public Autor getAutor() {
        return autor;
    }

    public int getAnoDePublicacao() {
        return anoDePublicacao;
    }

    public String getGenero() {
        return genero;
    }

    public boolean isDisponibilidade() {
        return disponibilidade;
    }

    @Override
    public String toString() {
        String status = disponibilidade ? "Disponível" : "Indisponivel";
        return "Nome livro: " + titulo + " - " + autor;
    }
}
