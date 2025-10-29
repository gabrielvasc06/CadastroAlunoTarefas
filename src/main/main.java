package main;
import modelo.Tarefa;
import modelo.Aluno;
import servicos.Gerenciador;

    public class main {
    public static void main(String[] args) {
        Gerenciador g = new Gerenciador();

        g.cadastrarAluno("Vanderson Gabriel", 18);
        g.cadastrarAluno("Gessica Silvino", 18);

        Aluno aluno = g.buscarAluno("Vanderson Gabriel");
            if (aluno != null) {
                aluno.adicionarTarefa(new Tarefa("Estudar Java"));
                aluno.adicionarTarefa(new Tarefa("Apredendo JavaScript"));
                aluno.exibirTarefas();

            }
    }
        }

