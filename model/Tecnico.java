
package model;

public class Tecnico extends Usuario {
    private String especialidade;

    public Tecnico(int id, String nome, String documento, String especialidade) {
        super(id, nome, documento);
        this.especialidade = especialidade;
    }

    @Override
    public String getTipo() {
        return "Tecnico Hospitalar";
    }
}
