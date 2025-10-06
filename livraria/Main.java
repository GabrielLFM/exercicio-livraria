package livraria;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Usuario> usuarios = new ArrayList<>();
        List<Livro> livros = new ArrayList<>();

        int opcao;
        do {
            System.out.println("\n===== LIVRARIA =====");
            System.out.println("1. Adicionar usuário");
            System.out.println("2. Adicionar livro");
            System.out.println("3. Emprestar livro");
            System.out.println("4. Devolver livro");
            System.out.println("5. Listar usuários");
            System.out.println("6. Listar livros");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome do usuário: ");
                    String nomeUsuario = scanner.nextLine();
                    System.out.print("ID do usuário: ");
                    int idUsuario = scanner.nextInt();
                    System.out.println("Email do usuário: ");
                    String emailUsuario = scanner.nextLine();
                    scanner.nextLine();
                    usuarios.add(new Usuario(idUsuario, nomeUsuario, emailUsuario) {
                        @Override
                        int getLimiteEmprestimos() {
                            return 0;
                        }
                    });
                    System.out.println("Usuário adicionado com sucesso!");
                    break;

                case 2:
                    System.out.print("Título do livro: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();
                    System.out.print("ID do livro: ");
                    int idLivro = scanner.nextInt();
                    scanner.nextLine();
                    livros.add(new Livro(idLivro, titulo, autor, Status.DISPONIVEL));
                    System.out.println("Livro adicionado com sucesso!");
                    break;

                case 3:
                    System.out.print("Digite o ID do livro para emprestar: ");
                    int idEmprestar = scanner.nextInt();
                    scanner.nextLine();
                    Livro livroEmprestar = encontrarLivroPorId(livros, idEmprestar);
                    if (livroEmprestar != null) {
                        livroEmprestar.emprestar();
                    } else {
                        System.out.println("Livro não encontrado!");
                    }
                    break;

                case 4:
                    System.out.print("Digite o ID do livro para devolver: ");
                    int idDevolver = scanner.nextInt();
                    scanner.nextLine();
                    Livro livroDevolver = encontrarLivroPorId(livros, idDevolver);
                    if (livroDevolver != null) {
                        livroDevolver.devolver();
                    } else {
                        System.out.println("Livro não encontrado!");
                    }
                    break;

                case 5:
                    System.out.println("\n--- Usuários cadastrados ---");
                    if (usuarios.isEmpty()) {
                        System.out.println("Nenhum usuário cadastrado.");
                    } else {
                        for (Usuario u : usuarios) {
                            System.out.println(u);
                        }
                    }
                    break;

                case 6:
                    System.out.println("\n--- Livros cadastrados ---");
                    if (livros.isEmpty()) {
                        System.out.println("Nenhum livro cadastrado.");
                    } else {
                        for (Livro l : livros) {
                            System.out.println(l);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static Livro encontrarLivroPorId(List<Livro> livros, int id) {
        for (Livro l : livros) {
            if (l.getIsbn() == id) {
                return l;
            }
        }
        return null;
    }
}
