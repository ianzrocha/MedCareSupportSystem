package model;

public abstract class Usuario {
    protected int id;
    protected String nome;
    protected String documento;

    public Usuario(int id, String nome, String documento) {
        this.id = id;
        this.nome = nome;
        this.documento = documento;
    }

    public String getNome() {
        return nome;
    }

    public String getDocumento() {
        return documento;
    }

    public abstract String getTipo();
}
