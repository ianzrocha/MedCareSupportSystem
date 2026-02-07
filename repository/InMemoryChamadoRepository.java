
package repository;

import model.Chamado;
import java.util.ArrayList;
import java.util.List;

public class InMemoryChamadoRepository implements IChamadoRepository {
    private List<Chamado> chamados = new ArrayList<>();

    @Override
    public void add(Chamado chamado) {
        chamados.add(chamado);
    }

    @Override
    public List<Chamado> getAll() {
        return chamados;
    }
}
