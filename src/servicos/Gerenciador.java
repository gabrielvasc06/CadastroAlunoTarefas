package servicos;
import modelo.Aluno;
import modelo.Tarefa;

import java.util.ArrayList;

public class Gerenciador {
    private ArrayList<Aluno> alunos = new ArrayList<>();

    public void cadastrarAluno(String nome, int idade) {
        alunos.add(new Aluno(nome, idade));

    }
    public Aluno buscarAluno(String nome) {
        for (Aluno a : alunos) {
            if (a.getNome().equalsIgnoreCase(nome)) {
                return a;
            }
        }
        return null;
            }
           public void listarAlunos() {
        for (Aluno a : alunos) {
            System.out.println("Aluno: " + a.getNome()+ ", idade: " + a.getIdade());
        }
           }
        }
