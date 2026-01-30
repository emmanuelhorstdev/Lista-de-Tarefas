import java.util.Scanner;

public class Menu {
    private Scanner scanner = new Scanner(System.in);
    private GerenciadorDeTarefas gerenciador = new GerenciadorDeTarefas();

    public void exibir() {
        int opcao = 0;
        do {

            System.out.println("\n--- Menu ---");
            System.out.println("Escolha uma das opções abaixo");
            System.out.println("1. Criar nova tarefa");
            System.out.println("2. Mostrar a lista de tarefas");
            System.out.println("3. Marcar uma tarefa como concluida");
            System.out.println("4. Remover uma tarefa");
            System.out.println("5. Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Digite o titulo da tarefa:");
                    String titulo = scanner.nextLine();

                    gerenciador.adicionar(new Tarefa(titulo));
                    System.out.println("Tarefa adicionada!");
                    break;

                case 2:
                    System.out.println("\n--- Lista de Tarefas ---");
                    if (gerenciador.estaVazia()) {
                        System.out.println("Lista está zerada no momento.");
                    } else {
                        gerenciador.listar();
                    }
                    break;

                case 3:
                    System.out.println("Digite o número da tarefa:");
                    int indice = Integer.parseInt(scanner.nextLine());

                    gerenciador.concluir(indice - 1);
                    System.out.println("Tarefa marcada como concluída!");
                    break;

                case 4:
                    System.out.println("Digite o número da tarefa para ser removida:");
                    indice = Integer.parseInt(scanner.nextLine());
                    gerenciador.remover(indice - 1);
                    break;

                case 5:
                    System.out.println("Saindo do sistema...");
                    break;
            }
        } while (opcao != 5);

        scanner.close();
    }
}
