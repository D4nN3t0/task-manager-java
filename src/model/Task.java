package model;

public class Task {

    private String titulo;
    private String descricao;
    private int id;
    private String status;

    public Task () {

    }

    public Task(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = "PENDENTE";
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


}
