import java.util.Scanner;
import java.time.LocalDateTime;
import java.util.InputMismatchException;

public class BibliotecaController {

    public static void main(String[] args) {

        Biblioteca listaLivrosDisponiveis = new Biblioteca();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("Deseja ver a lista de livro disponiveis? (Digite s para continuar e n Para encerrar) ");
            String opcao = sc.next();

            if (opcao.equalsIgnoreCase("s")) {
                System.out.println("======== Lista de Livros Disponiveis ======== ");

                for (Livro livro : listaLivrosDisponiveis.getLivros()) {
                    if (livro.getDisponivel()) {
                        System.out.println(livro);
                    }
                }

                while (true) {

                    try {
                        System.out.println("Selecione um livro para emprestar! (digite o id do livro desejado) ");
                        int idEmprestar = sc.nextInt();

                        boolean encontrado = false;
                        String cliente;

                        for (Livro livro : listaLivrosDisponiveis.getLivros()) {

                            if (idEmprestar == livro.getId()) {
                                livro.setDisponivel(false);
                                encontrado = true;

                                System.out.println("Informe seu nome completo: ");
                                sc.nextLine();
                                cliente = sc.nextLine();

                                Emprestimo emprestimo = new Emprestimo(
                                        listaLivrosDisponiveis.getEmprestimos().size() + 1,
                                        livro,
                                        cliente,
                                        LocalDateTime.now(),
                                        null);

                                listaLivrosDisponiveis.getEmprestimos().add(emprestimo);

                                System.out
                                        .println("Parabéns " + cliente + ", O empréstimo foi realizado com sucesso! ");
                                System.out.println("Obrigado pela preferência. Até logo! ");
                                sc.close();
                                return;
                            }
                        }

                        if (!encontrado) {
                            System.out.println("Id Inválido!");
                        }

                    } catch (InputMismatchException e) {

                        System.out.println("Entrada inválida, digite um id válido! ");
                        sc.nextLine();
                    }

                }

            } else if (opcao.equalsIgnoreCase("n")) {
                System.out.println("Programa encerrado! ");
                sc.close();
                return;
            } else {
                System.out.println("Entrada inválida! ");
            }
        }
    }

}
