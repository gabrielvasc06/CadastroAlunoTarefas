package modelo;

import java.util.ArrayList;

public class Aluno {
    private String nome;
    private int idade;
    private ArrayList<Tarefa> tarefas = new ArrayList<>();

    public Aluno(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public void exibirTarefas() {
        System.out.println("Tarefas de " + nome + ":");
        for (Tarefa t : tarefas) {
            System.out.println("- " + t.getDescricao());
        }
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public int getIdade() { return idade; }
}
