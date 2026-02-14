package app;

import controller.FinTracker;
import exceptions.EntradaInvalidaException;
import model.Transacao;
import model.TransacaoMensal;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        FinTracker finTracker = new FinTracker();

        int opcao;

        do {
            System.out.println("\n===== FINTRACK - SEU CONTROLE FINANCEIRO =====");
            System.out.println("1. Adicionar nova transação");
            System.out.println("2. Listar transações");
            System.out.println("3. Mostrar saldo atual");
            System.out.println("4. Remover transação");
            System.out.println("5. Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {

                    case 1:
                        System.out.print("Descrição: ");
                        String descricao = scanner.nextLine();

                        System.out.print("Valor: ");
                        double valor = Double.parseDouble(scanner.nextLine());

                        boolean ehReceita;

                        while (true) {
                            System.out.print("É receita? (s/n): ");
                            String tipoInput = scanner.nextLine();

                            if (tipoInput.equalsIgnoreCase("s")) {
                                ehReceita = true;
                                break;
                            } else if (tipoInput.equalsIgnoreCase("n")) {
                                ehReceita = false;
                                break;
                            } else {
                                System.out.println("Digite apenas 's' ou 'n'.");
                            }
                        }

                        boolean mensal;

                        while (true) {
                            System.out.print("É mensal? (s/n): ");
                            String mensalInput = scanner.nextLine();

                            if (mensalInput.equalsIgnoreCase("s")) {
                                mensal = true;
                                break;
                            } else if (mensalInput.equalsIgnoreCase("n")) {
                                mensal = false;
                                break;
                            } else {
                                System.out.println("Digite apenas 's' ou 'n'.");
                            }
                        }

                        if (valor <= 0) {
                            throw new EntradaInvalidaException("Valor deve ser positivo.");
                        }

                        if (mensal) {
                            finTracker.adicionarTransacao(
                                    new TransacaoMensal(descricao, valor, ehReceita, LocalDate.now())
                            );
                        } else {
                            finTracker.adicionarTransacao(
                                    new Transacao(descricao, valor, ehReceita, LocalDate.now())
                            );
                        }

                        break;

                    case 2:
                        finTracker.listarTransacoes();
                        break;

                    case 3:
                        System.out.println("Saldo atual: R$ " + finTracker.calcularSaldoTotal());
                        break;

                    case 4:
                        if (finTracker.estaVazia()) {
                            System.out.println("Nenhuma transação para remover.");
                            break;
                        }
                        finTracker.listarTransacoes();
                        System.out.print("Digite o índice para remover: ");
                        int indice = Integer.parseInt(scanner.nextLine());
                        finTracker.removerTransacao(indice);
                        break;

                    case 5:
                        System.out.println("Encerrando sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Entrada numérica inválida.");
                opcao = 0;
            } catch (EntradaInvalidaException e) {
                System.out.println(e.getMessage());
                opcao = 0;
            }

        } while (opcao != 5);

        scanner.close();
    }
}
