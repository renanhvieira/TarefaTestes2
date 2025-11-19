package br.com.rpires.service;

import br.com.rpires.model.Contrato;
import java.util.List;

public interface IContratoService {
    String salvar();
    Contrato buscar(Long id);
    List<Contrato> buscarTodos();
    String atualizar(Contrato contrato);
    boolean excluir(Long id);
}
