package livraria;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        livros = new ArrayList<>();
        emprestimos = new ArrayList<>();
    }
    public void adicionarLivro(Livro l) {
        livros.add(l);
    }

    public void emprestarLivro(Usuario usuario, int isbn) {
        Livro l = buscaCodigo(isbn);
        if (l != null && livros.contains(l)) {
            l.emprestar();
            emprestimos.add(new Emprestimo(l,usuario));
            System.out.println("Emprestado com sucesso!");
        }
        else if (emprestimos.contains(l)) {
            System.out.println("Livro já está emprestado!");
        }
        else {
            System.out.println("Livro inesistente!");
        }
    }

    public Livro buscaCodigo(int isbn) {
        for (Livro l : livros) {
            if (l.getIsbn() == isbn) {
                return l;
            }
        }
        return null;
    }

    public void devolverLivro(Livro l) {
        if (l != null ) {
            if (emprestimos.contains(l)) {
                emprestimos.remove(l);
                System.out.println("Devolvido com sucesso!");
            }else if (livros.contains(l)) {
                System.out.println("O livro não foi encontrado na lista!");
            }
        }else{
            System.out.println("Livro inesistente!");
        }
    }
}
