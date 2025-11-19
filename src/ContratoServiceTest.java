package br.com.rpires;

import br.com.rpires.dao.ContratoDao;
import br.com.rpires.dao.IContratoDao;
import br.com.rpires.dao.mocks.ContratoDaoMock;
import br.com.rpires.model.Contrato;
import br.com.rpires.service.ContratoService;
import br.com.rpires.service.IContratoService;
import org.junit.Assert;
import org.junit.Test;

import java.util.List;

public class ContratoServiceTest {

    @Test
    public void salvarTest() {
        IContratoDao dao = new ContratoDaoMock();
        IContratoService service = new ContratoService(dao);
        String retorno = service.salvar();
        Assert.assertEquals("Sucesso", retorno);
    }

    @Test(expected = UnsupportedOperationException.class)
    public void esperadoErroNoSalvarComBancoDeDadosTest() {
        IContratoDao dao = new ContratoDao();
        IContratoService service = new ContratoService(dao);
        service.salvar();
    }

    @Test
    public void buscarAtualizarExcluirTest() {
        ContratoDaoMock dao = new ContratoDaoMock();
        IContratoService service = new ContratoService(dao);

        service.salvar();
        List<Contrato> todos = service.buscarTodos();
        Assert.assertFalse(todos.isEmpty());
        Long id = todos.get(0).getId();

        Contrato encontrado = service.buscar(id);
        Assert.assertNotNull(encontrado);

        Contrato novos = new Contrato(id, "Atualizado");
        String atualizar = service.atualizar(novos);
        Assert.assertEquals("Sucesso", atualizar);

        Contrato atualizado = service.buscar(id);
        Assert.assertEquals("Atualizado", atualizado.getDescricao());

        boolean excluiu = service.excluir(id);
        Assert.assertTrue(excluiu);
    }
}
