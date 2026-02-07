
package model;

import interfaces.*;
import java.util.ArrayList;
import java.util.List;

public class Chamado implements IAtribuivel, IEncerravel {
    private int id;
    private String descricao;
    private Categoria categoria;
    private String status;
    private Cliente solicitante;
    private Tecnico tecnicoResponsavel;
    private List<HistoricoChamado> historico;

    public Chamado(int id, String descricao, Cliente solicitante, Categoria categoria) {
        this.id = id;
        this.descricao = descricao;
        this.solicitante = solicitante;
        this.categoria = categoria;
        this.status = "Aberto";
        this.historico = new ArrayList<>();
    }

    @Override
    public void atribuirTecnico(Tecnico tecnico) {
        this.tecnicoResponsavel = tecnico;
        this.status = "Em Andamento";
        historico.add(new HistoricoChamado("Tecnico " + tecnico.nome + " atribuido."));
    }

    @Override
    public void encerrarChamado() {
        this.status = "Encerrado";
        historico.add(new HistoricoChamado("Chamado encerrado."));
    }

    @Override
    public boolean estaEncerrado() {
        return status.equals("Encerrado");
    }
}
