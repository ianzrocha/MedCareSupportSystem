
package model;

public class Cliente extends Usuario {
    private String endereco;

    public Cliente(int id, String nome, String documento, String endereco) {
        super(id, nome, documento);
        this.endereco = endereco;
    }

    @Override
    public String getTipo() {
        return "Paciente";
    }
}
