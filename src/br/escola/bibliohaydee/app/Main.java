package br.escola.bibliohaydee.app;

import br.escola.bibliohaydee.model.Autor;
import br.escola.bibliohaydee.model.Livro;
import br.escola.bibliohaydee.model.Usuario;
import br.escola.bibliohaydee.model.Emprestimo;


import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        List<Livro> listaLivros = new ArrayList<>();
        List<Autor> listaAutores = new ArrayList<>();
        List<Usuario> listaUsuarios = new ArrayList<>();
        List<Emprestimo> listaEmprestimos = new ArrayList<>();

        int opcao = 0;

        while (opcao != 8) {
            System.out.println("**** MENU DE CADASTRO ****");
            System.out.println("1. Cadastrar autores");
            System.out.println("2. Cadastrar livros");
            System.out.println("3. Listar todos os livros");
            System.out.println("4. Pesquisar livro por titulo");
            System.out.println("5. Cadastrar usuario");
            System.out.println("6. Registrar emprestimo");
            System.out.println("7. Verificar disponibilidade");
            System.out.println("8. Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do autor: ");
                    String nomeAutor = scanner.nextLine();

                    System.out.print("Digite a nacionalidade do autor: ");
                    String nacionalidade = scanner.nextLine();

                    System.out.print("Digite o ano de nascimente do autor: ");
                    int anoNascimente = scanner.nextInt();

                    Autor autor = new Autor(nomeAutor, nacionalidade, anoNascimente);
                    listaAutores.add(autor);
                    System.out.println("Autor cadastrado com sucesso!");
                    break;

                case 2:
                    if(listaAutores.isEmpty()) {
                        System.out.println("Nenhum Autor cadastrado!");
                        break;
                    }

                    System.out.print("Digite o titulo do livro: ");
                    String tituloLivro = scanner.nextLine();

                    System.out.print("Digite o isbn do livro: ");
                    long isbnId = scanner.nextLong();

                    System.out.print("Digite o ano de publicacao do livro: ");
                    int anoDePublicacao = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Digite o genero do livro: ");
                    String generoLivro = scanner.nextLine();

                    System.out.print("\n--- Selecione o Autor --- ");
                    for (int i = 0; i < listaAutores.size(); i++) {
                        System.out.println("[" + i + "]" + listaAutores.get(i).toString());
                    }
                    System.out.println("Digite o numero correspondente ao autor: ");
                    int indiceAutor = scanner.nextInt();
                    scanner.nextLine();

                    if (indiceAutor < 0 || indiceAutor > listaAutores.size()) {
                        System.out.println("Opcao invalida! Operacao cancelada.\n");
                        break;
                    }
                    Autor autorSelecionado = listaAutores.get(indiceAutor);

                    Livro novolivro = new Livro(tituloLivro, isbnId, autorSelecionado,  anoDePublicacao, generoLivro);
                    listaLivros.add(novolivro);

                    System.out.println("Livro cadastrado com sucesso!");
                    break;

                case 3:
                    System.out.println("\n--- LIVROS CADASTRADOS ---");
                    if (listaLivros.isEmpty()) {
                        System.out.println("Nenhum livro cadastrado ainda.");
                    } else {
                        for (Livro livro :listaLivros){
                            System.out.println(livro.toString());
                        }
                    }
                    break;

                case 4:
                     pesquisarPorTitulo(listaLivros);

                    break;

                case 5:
                    System.out.print("Digite o nome do usuario: ");
                    String nomeUsuario = scanner.nextLine();

                    System.out.print("Digite a matricula do usuario: ");
                    String matriculaUsuario = scanner.nextLine();

                    System.out.print("Digite o tipo (ALUNO ou PROFESSOR): ");
                    String tipoUsuario = scanner.nextLine().trim().toUpperCase();

                    try {
                        Usuario novoUsuario = new Usuario(nomeUsuario, matriculaUsuario, tipoUsuario);
                        listaUsuarios.add(novoUsuario);
                        System.out.println("Usuario cadastrado com sucesso!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro ao cadastrar: " + e.getMessage());
                    }
                    break;

                case 6:
                    registrarEmprestimo(scanner, listaLivros, listaUsuarios, listaEmprestimos);
                    break;

                case 7:
                    verificarDisponibilidade(scanner, listaLivros);
                    break;

                case 8:
                    System.out.print("Digite a matricula do usuario: ");
                    String mat = scanner.nextLine().trim();
                    Usuario userAlvo = null;
                    for (Usuario u : listaUsuarios) {
                        if (u.getMatricula().equalsIgnoreCase(mat)) {
                            userAlvo = u;
                            break;
                        }
                    }
                    if (userAlvo == null) {
                        System.out.println("Usuario nao encontrado.");
                    } else {
                        System.out.print("Digite o novo limite de emprestimos: ");
                        int novoLimite = scanner.nextInt();
                        scanner.nextLine();
                        userAlvo.setLimiteEmprestimo(novoLimite);
                        System.out.println("Limite atualizado com sucesso!");
                    }
                    break;


            }
        }


        scanner.close();
    }
    private static void pesquisarPorTitulo(List<Livro> livros) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o titulo do livro: ");
        String termoDigitado = scanner.nextLine();

        if (termoDigitado == null || termoDigitado.trim().isEmpty()) {
            System.out.println("Erro: O termp buscado não pode ser vazio. \n");
            return;
        }
        String termoPadronizado = termoDigitado.trim().toLowerCase();
        boolean encontrouAlgum = false;

        System.out.println("\n--- RESULTADOS DA BUSCA ---");
        for (Livro livro : livros) {
            String tituloLivroPadronizado = livro.getTitulo().trim().toLowerCase();


            if (tituloLivroPadronizado.contains(termoPadronizado)) {
                System.out.println(livro.toString());
                encontrouAlgum = true;
            }

        }
        if (!encontrouAlgum) {
            System.out.println("Nenhum livro encontrado com o termo digitado.");
        }
        System.out.println();
    }
    private static void registrarEmprestimo(
            Scanner scanner,
            List<Livro> listaLivros,
            List<Usuario> listaUsuarios,
            List<Emprestimo> listaEmprestimos) {

        System.out.print("Digite o ISBN do livro: ");
        long isbnBuscado = scanner.nextLong();
        scanner.nextLine(); // limpar buffer

        Livro livroEncontrado = null;
        for (Livro livro : listaLivros) {
            if (livro.getIsbn() == isbnBuscado) {
                livroEncontrado = livro;
                break;
            }
        }

        if (livroEncontrado == null) {
            System.out.println("Livro nao encontrado com o ISBN informado.");
            return;
        }

        System.out.print("Digite a matricula do usuario: ");
        String matriculaBuscada = scanner.nextLine().trim();

        Usuario usuarioEncontrado = null;
        for (Usuario usuario : listaUsuarios) {
            if (usuario.getMatricula().equalsIgnoreCase(matriculaBuscada)) {
                usuarioEncontrado = usuario;
                break;
            }
        }

        if (usuarioEncontrado == null) {
            System.out.println("Usuario nao encontrado com a matricula informada.");
            return;
        }

        if (!usuarioEncontrado.podeEmprestar()) {
            System.out.println("Emprestimo recusado: o usuario atingiu o limite de emprestimos ativos.");
            return;
        }

        if (!livroEncontrado.emprestar()) {
            System.out.println("Emprestimo recusado: este livro ja esta emprestado/indisponivel.");
            return;
        }

        usuarioEncontrado.registrarEmprestimo();
        Emprestimo novoEmprestimo = new Emprestimo(livroEncontrado, usuarioEncontrado);
        listaEmprestimos.add(novoEmprestimo);

        System.out.println("Emprestimo registrado com sucesso!");
        System.out.println(novoEmprestimo);
    }
    private static void verificarDisponibilidade(Scanner scanner, List<Livro> listaLivros) {
        System.out.print("Digite o ISBN do livro: ");
        long isbnBuscado = scanner.nextLong();
        scanner.nextLine(); // limpar buffer

        Livro livroEncontrado = null;
        for (Livro livro : listaLivros) {
            if (livro.getIsbn() == isbnBuscado) {
                livroEncontrado = livro;
                break;
            }
        }

        if (livroEncontrado == null) {
            System.out.println("Erro: nenhum livro encontrado com o ISBN informado.");
            return;
        }

        if (livroEncontrado.estaDisponivel()) {
            System.out.println("O livro \"" + livroEncontrado.getTitulo() + "\" esta DISPONIVEL.");
        } else {
            System.out.println("O livro \"" + livroEncontrado.getTitulo() + "\" esta EMPRESTADO.");
        }
    }


}
