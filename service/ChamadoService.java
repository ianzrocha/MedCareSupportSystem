
package service;

import model.*;
import repository.IChamadoRepository;

public class ChamadoService {
    private IChamadoRepository repository;

    public ChamadoService(IChamadoRepository repository) {
        this.repository = repository;
    }

    public Chamado criarChamado(String descricao, Cliente cliente, Categoria categoria) {
        int id = repository.getAll().size() + 1;
        Chamado chamado = new Chamado(id, descricao, cliente, categoria);
        repository.add(chamado);
        return chamado;
    }
}
