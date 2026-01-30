import java.util.ArrayList;
import java.io.*;

public class GerenciadorDeTarefas {
    private ArrayList<Tarefa> tarefas = new ArrayList<>();
    private static final String ARQUIVO = "tarefas.txt";

    public boolean estaVazia() {
        return tarefas.isEmpty();
    }
    public void adicionar (Tarefa tarefa) {
        tarefas.add(tarefa);
        salvarEmArquivo();
    }
    public void listar() {
        for (int i = 0; i < tarefas.size(); i++) {
            System.out.println((i + 1) + " - " + tarefas.get(i));
        }
    }

    public void concluir(int indice) {
        if (indice >= 0 && indice < tarefas.size()) {
            tarefas.get(indice).concluir();
            salvarEmArquivo();
            System.out.println("Tarefa concluida!");
        } else {
            System.out.println("Indice invalido");
        }
        }

        public void remover(int indice) {
        if (indice >= 0 && indice < tarefas.size()) {
            tarefas.remove(indice);
            salvarEmArquivo();
            System.out.println("Tarefa removida com sucesso!");
        } else {
            System.out.println("Tarefa não existente com este indice.");
        }
    }
    public GerenciadorDeTarefas() {
        carregarArquivo();
    }

    private void salvarEmArquivo() {
        try(PrintWriter writer = new PrintWriter(new FileWriter(ARQUIVO))) {

            for (Tarefa t : tarefas) {
                writer.println(t.getTitulo() + ";" + t.isConcluida());
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo.");
        }
    }
    private void carregarArquivo() {
        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;

            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");
                String titulo = partes [0];
                boolean concluida = Boolean.parseBoolean(partes[1]);

                tarefas.add(new Tarefa(titulo, concluida));
            }
        } catch (IOException e) {
            System.out.println("Arquivo não existe.");
        }
    }

}
