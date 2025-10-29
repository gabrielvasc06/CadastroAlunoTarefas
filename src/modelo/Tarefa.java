package modelo;

public class Tarefa {
    private String descricao;
    private boolean concluida;

    public Tarefa(String descricao) {
        this.descricao = descricao;
        this.concluida = true;
}
    public void concluir() {
    this.concluida = true;
}
    public String getDescricao() {
        return descricao + (concluida ? " (Concluida)" :  " (Pendente) ");
    }
}