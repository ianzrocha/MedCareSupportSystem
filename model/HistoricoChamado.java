
package model;

import java.time.LocalDateTime;

public class HistoricoChamado {
    private LocalDateTime data;
    private String descricao;

    public HistoricoChamado(String descricao) {
        this.data = LocalDateTime.now();
        this.descricao = descricao;
    }
}
