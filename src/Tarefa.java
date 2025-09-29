public class Tarefa {
    private String descricao;
    private String status;

    public Tarefa(String nome) {
        this.descricao = nome;
        this.status = "Não";
    }

    public String getDescricao() {
        return descricao;
    }

    public void setNome(String nome) {
        this.descricao = nome;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}