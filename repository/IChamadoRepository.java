
package repository;

import model.Chamado;
import java.util.List;

public interface IChamadoRepository {
    void add(Chamado chamado);
    List<Chamado> getAll();
}
