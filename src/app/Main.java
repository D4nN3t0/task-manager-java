package app;

import model.Task;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner leia = new Scanner(System.in);
        ArrayList<Task> list = new ArrayList<>();
        boolean leave = false;

        do {
            System.out.println("""
                    ===== TASK MANAGER =====
                    [1] - Criar tarefa
                    [2] - Listar tarefas
                    [3] - Marcar como concluída
                    [4] - Marcar como lendo
                    [5] - Remover tarefa
                    [0] - Sair""");
            System.out.println("\nDigite a opção válida: ");
            int opcao = leia.nextInt();
            leia.nextLine();

            switch (opcao) {
                case 0:
                    System.out.println("Saindo...");
                    leave = true;
                    break;
                case 1:
                    System.out.println("\nNome do título: ");
                    String titulo = leia.nextLine();
                    System.out.println("\nDescrição: ");
                    String descricao = leia.nextLine();
                    Task tarefa = new Task(titulo, descricao);
                    list.add(tarefa);
                    System.out.println("\nTarefa criada com sucesso!");
                    break;
                case 2:
                    if (list.isEmpty()) {
                        System.out.println("\nNenhuma tarefa cadastrada");
                    } else {
                        listarTarefas(list);
                    }
                    break;
                case 3:
                    if (list.isEmpty()) {
                        System.out.println("\nNão existe tarefa cadastrada");
                    } else {
                        listarTarefas(list);
                        while (true) {
                            System.out.println("\nQual tarefa deseja selecionar? [0] Para Sair.");
                            int indice = leia.nextInt();
                            if (indice == 0) {
                                System.out.println("Operação cancelada!");
                                break;
                            }
                            if (indice < 1 || indice > list.size()) {
                                System.out.println("\nOpção inválida. Tente novamente");
                                continue;
                            } else {
                                Task tarefaSelecionada = list.get(indice - 1);
                                if (tarefaSelecionada.getStatus().equals("CONCLUÍDA")) {
                                    System.out.println("\nA tarefa já está marcada como concluída.");
                                    continue;
                                } else {
                                    tarefaSelecionada.setStatus("CONCLUÍDA");
                                    System.out.printf("\nA tarefa %s foi marcada como concluída com sucesso!%n", tarefaSelecionada.getTitulo());
                                    break;
                                }

                            }
                        }
                    }
                    break;
                case 4:
                    if (list.isEmpty()) {
                        System.out.println("\nNão existe tarefa cadastrada");
                    } else {
                        listarTarefas(list);
                        while (true) {
                            System.out.println("Qual tarefa deseja selecionar? [0] Para Sair.");
                            int indice = leia.nextInt();
                            if (indice == 0) {
                                System.out.println("Operação cancelada!");
                                break;
                            }
                            if (indice < 1 || indice > list.size()) {
                                System.out.println("Opção inválida. Tente novamente");
                                continue;
                            } else {
                                Task tarefaSelecionada = list.get(indice - 1);
                                if (tarefaSelecionada.getStatus().equals("LENDO")) {
                                    System.out.println("A tarefa já está como LENDO.");
                                    continue;
                                } else {
                                    tarefaSelecionada.setStatus("LENDO");
                                    System.out.printf("A tarefa %s foi marcada como \"lendo\" com sucesso!%n", tarefaSelecionada.getTitulo());
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 5:
                    if (list.isEmpty()) {
                        System.out.println("\nNão existe tarefa cadastrada");
                    } else {
                        listarTarefas(list);
                        while (true) {
                            System.out.println("\nQual tarefa deseja remover? [0] Para Sair.");
                            int indice = leia.nextInt();
                            if (indice == 0) {
                                System.out.println("Operação cancelada!");
                                break;
                            }
                            if (indice < 1 || indice > list.size()) {
                                System.out.println("\nOpção inválida. Tente novamente");
                                continue;
                            } else {
                                Task removida = list.remove(indice - 1);
                                System.out.printf("%nTarefa \"%s\" removida com sucesso!%n", removida.getTitulo());
                                break;
                            }
                        }
                    }
                    break;
                default:
                    System.out.println("\nOpção inválida. Tente novamente");
            }

        } while (!leave);

    }

    public static void listarTarefas(ArrayList<Task> list) {
        int contador = 1;
        System.out.printf("%n===== LISTA DE TAREFAS =====%n");

        for (Task t : list) {

            System.out.printf("[%d] %s%n", contador, t.getTitulo());
            System.out.printf("Descrição: %s%n", t.getDescricao());
            System.out.printf("Status: %s%n", t.getStatus());
            System.out.println("");

            contador++;
        }
    }

    public static void carregarTarefas() {

    }
}
