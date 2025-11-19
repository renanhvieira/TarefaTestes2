package br.com.rpires.dao;

import br.com.rpires.model.Contrato;
import java.util.List;

public interface IContratoDao {
    String salvar(Contrato contrato);
    Contrato buscar(Long id);
    List<Contrato> buscarTodos();
    String atualizar(Contrato contrato);
    boolean excluir(Long id);
}
