package br.com.fiap.biblioteca.app;


import br.com.fiap.biblioteca.dao.LivroDao;
import br.com.fiap.biblioteca.dao.LivroDaoImpl;
import br.com.fiap.biblioteca.model.Livro;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

        public class Main {

            private static final Scanner scanner = new Scanner(System.in);
            private static LivroDao livroDao = new LivroDaoImpl();

            public static void main(String[] args) {
                boolean sair = false;

                while (!sair) {
                    mostrarMenu();
                    String opcao = scanner.nextLine().trim();

                    switch (opcao) {
                        case "1":
                            cadastrar();
                            break;
                        case "2":
                            listar();
                            break;
                        case "3":
                            pesquisarPorId();
                            break;
                        case "4":
                            atualizar();
                            break;
                        case "5":
                            remover();
                            break;
                        case "6":
                            pesquisarPorAtributo();
                            break;
                        case "0":
                            sair = true;
                            System.out.println("Encerrando o sistema...");
                            break;
                        default:
                            System.out.println("Opção inválida, tente novamente.");
                    }
                    System.out.println();
                }

                scanner.close();
            }

            private static void mostrarMenu() {
                System.out.println("====== SISTEMA DE BIBLIOTECA ======");
                System.out.println("1 - Cadastrar Livro");
                System.out.println("2 - Listar Livros");
                System.out.println("3 - Pesquisar Livro por ID");
                System.out.println("4 - Atualizar Livro");
                System.out.println("5 - Remover Livro");
                System.out.println("6 - Pesquisar Livro por Atributo");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opção: ");
            }

            private static void cadastrar() {
                try {
                    System.out.println("--- CADASTRAR LIVRO ---");
                    System.out.print("Título: ");
                    String titulo = lerObrigatorio("Título");

                    System.out.print("Autor: ");
                    String autor = lerObrigatorio("Autor");

                    System.out.print("ISBN (opcional): ");
                    String isbn = scanner.nextLine().trim();

                    System.out.print("Ano de publicação (opcional): ");
                    Integer ano = lerInteiroOpcional();

                    System.out.print("Editora (opcional): ");
                    String editora = scanner.nextLine().trim();

                    System.out.print("Disponível? (s/n): ");
                    boolean disponivel = lerBooleano();

                    Livro livro = new Livro(null, titulo, autor, isbn, ano, editora, disponivel);
                    Livro novo = livroDao.cadastrar(livro);
                    System.out.println("Livro cadastrado com sucesso! ID: " + novo.getId());
                } catch (Exception e) {
                    System.err.println("Erro ao cadastrar: " + e.getMessage());
                }
            }

            private static void listar() {
                try {
                    System.out.println("--- LISTA DE LIVROS ---");
                    List<Livro> lista = livroDao.listar();
                    if (lista.isEmpty()) {
                        System.out.println("Nenhum livro encontrado.");
                    } else {
                        lista.forEach(System.out::println);
                    }
                } catch (Exception e) {
                    System.err.println("Erro ao listar: " + e.getMessage());
                }
            }

            private static void pesquisarPorId() {
                try {
                    System.out.print("Informe o ID: ");
                    Long id = lerLong();
                    Optional<Livro> opt = livroDao.pesquisarPorId(id);
                    if (opt.isPresent()) {
                        System.out.println(opt.get());
                    } else {
                        System.out.println("Livro não encontrado.");
                    }
                } catch (Exception e) {
                    System.err.println("Erro na pesquisa: " + e.getMessage());
                }
            }

            private static void atualizar() {
                try {
                    System.out.print("Informe o ID do livro a atualizar: ");
                    Long id = lerLong();

                    Optional<Livro> opt = livroDao.pesquisarPorId(id);
                    if (opt.isEmpty()) {
                        System.out.println("Livro não encontrado.");
                        return;
                    }

                    Livro livro = opt.get();
                    System.out.println("Deixe em branco para manter o valor atual.");

                    System.out.print("Novo título (" + livro.getTitulo() + "): ");
                    String titulo = scanner.nextLine().trim();
                    if (!titulo.isEmpty()) livro.setTitulo(titulo);

                    System.out.print("Novo autor (" + livro.getAutor() + "): ");
                    String autor = scanner.nextLine().trim();
                    if (!autor.isEmpty()) livro.setAutor(autor);

                    System.out.print("Novo ISBN (" + livro.getIsbn() + "): ");
                    String isbn = scanner.nextLine().trim();
                    if (!isbn.isEmpty()) livro.setIsbn(isbn);

                    System.out.print("Novo ano (" + livro.getAnoPublicacao() + "): ");
                    Integer ano = lerInteiroOpcional();
                    if (ano != null) livro.setAnoPublicacao(ano);

                    System.out.print("Nova editora (" + livro.getEditora() + "): ");
                    String editora = scanner.nextLine().trim();
                    if (!editora.isEmpty()) livro.setEditora(editora);

                    System.out.print("Disponível (S/N) [" + (livro.isDisponivel() ? "S" : "N") + "]: ");
                    String disp = scanner.nextLine().trim().toLowerCase();
                    if (disp.equals("s")) livro.setDisponivel(true);
                    else if (disp.equals("n")) livro.setDisponivel(false);

                    livroDao.atualizar(livro);
                    System.out.println("Livro atualizado com sucesso!");

                } catch (Exception e) {
                    System.err.println("Erro ao atualizar: " + e.getMessage());
                }
            }

            private static void remover() {
                try {
                    System.out.print("Informe o ID do livro a remover: ");
                    Long id = lerLong();

                    System.out.print("Tem certeza que deseja remover o livro ID " + id + "? (s/n): ");
                    String confirma = scanner.nextLine().trim().toLowerCase();
                    if (!confirma.equals("s")) {
                        System.out.println("Remoção cancelada.");
                        return;
                    }

                    livroDao.remover(id);
                    System.out.println("Livro removido com sucesso!");
                } catch (Exception e) {
                    System.err.println("Erro ao remover: " + e.getMessage());
                }
            }

            private static void pesquisarPorAtributo() {
                try {
                    System.out.println("--- PESQUISAR POR ATRIBUTO ---");
                    System.out.println("1 - Por título");
                    System.out.println("2 - Por autor");
                    System.out.print("Escolha: ");
                    String opc = scanner.nextLine().trim();

                    List<Livro> resultados;
                    if (opc.equals("1")) {
                        System.out.print("Digite parte do título: ");
                        String titulo = scanner.nextLine().trim();
                        resultados = livroDao.pesquisarPorTitulo(titulo);
                    } else if (opc.equals("2")) {
                        System.out.print("Digite parte do autor: ");
                        String autor = scanner.nextLine().trim();
                        resultados = livroDao.pesquisarPorAutor(autor);
                    } else {
                        System.out.println("Opção inválida.");
                        return;
                    }

                    if (resultados.isEmpty()) {
                        System.out.println("Nenhum livro encontrado.");
                    } else {
                        resultados.forEach(System.out::println);
                    }

                } catch (Exception e) {
                    System.err.println("Erro na pesquisa: " + e.getMessage());
                }
            }

            // ===== MÉTODOS DE LEITURA AUXILIARES =====

            private static String lerObrigatorio(String campo) {
                while (true) {
                    String valor = scanner.nextLine().trim();
                    if (!valor.isEmpty()) return valor;
                    System.out.print(campo + " é obrigatório. Digite novamente: ");
                }
            }

            private static Integer lerInteiroOpcional() {
                String valor = scanner.nextLine().trim();
                if (valor.isEmpty()) return null;
                try {
                    return Integer.parseInt(valor);
                } catch (NumberFormatException e) {
                    System.out.print("Valor inválido. Digite um número ou deixe em branco: ");
                    return lerInteiroOpcional();
                }
            }

            private static Long lerLong() {
                while (true) {
                    try {
                        return Long.parseLong(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.print("ID inválido, digite novamente: ");
                    }
                }
            }

            private static boolean lerBooleano() {
                while (true) {
                    String valor = scanner.nextLine().trim().toLowerCase();
                    if (valor.equals("s") || valor.equals("sim")) return true;
                    if (valor.equals("n") || valor.equals("nao") || valor.equals("não")) return false;
                    System.out.print("Digite 's' para sim ou 'n' para não: ");
                }
            }
        }





