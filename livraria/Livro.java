package livraria;

import java.math.BigInteger;

public class Livro implements Emprestavel {

    private int isbn;
    private String titulo;
    private String autor;
    private Status status;

    public Livro(int isbn, String titulo, String autor, Status status) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.status = Status.DISPONIVEL;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getIsbn() {
        return isbn;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = Status.DISPONIVEL;
    }

    public void emprestar(){
        if (status == Status.DISPONIVEL) {
            status = Status.EMPRESTADO;
            System.out.println("Livro emprestado com sucesso!");
        } else {
            System.out.println("Livro já está emprestado.");
        }
    }


    public void devolver() {
        if (status == Status.EMPRESTADO) {
            status = Status.DISPONIVEL;
            System.out.println("Livro devolvido com sucesso!");
        } else {
            System.out.println("Livro já está disponível.");
        }
    }

    @Override
    public void emprestar(Usuario u) {

    }
}