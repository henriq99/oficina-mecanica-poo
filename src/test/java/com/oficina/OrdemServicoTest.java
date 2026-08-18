package com.oficina;

import com.oficina.exception.OperacaoInvalidaException;
import com.oficina.model.Cliente;
import com.oficina.model.Peca;
import com.oficina.model.TipoCliente;
import com.oficina.model.Veiculo;
import com.oficina.model.servico.Revisao;
import com.oficina.ordem.OrdemServico;
import com.oficina.ordem.StatusOrdem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrdemServicoTest {

    private final Veiculo veiculo = new Veiculo("AAA1A11", "Gol", 2015, 90000);

    @Test
    void aplicaDescontoParaClienteVip() {
        Cliente vip = new Cliente("Ana", "000.000.000-00", TipoCliente.VIP);
        OrdemServico ordem = new OrdemServico(1, vip, veiculo);
        ordem.adicionarItem(new Peca("Vela de ignição", 100.0, 1));

        assertEquals(100.0, ordem.calcularValorBruto());
        assertEquals(90.0, ordem.calcularValorFinal(), 0.001);
    }

    @Test
    void naoAplicaDescontoParaClienteComum() {
        Cliente comum = new Cliente("Bruno", "111.111.111-11", TipoCliente.COMUM);
        OrdemServico ordem = new OrdemServico(2, comum, veiculo);
        ordem.adicionarItem(new Peca("Vela de ignição", 100.0, 1));

        assertEquals(100.0, ordem.calcularValorFinal(), 0.001);
    }

    @Test
    void naoDeixaFinalizarOrdemSemItens() {
        Cliente cliente = new Cliente("Carla", "222.222.222-22", TipoCliente.COMUM);
        OrdemServico ordem = new OrdemServico(3, cliente, veiculo);

        assertThrows(OperacaoInvalidaException.class, ordem::finalizar);
    }

    @Test
    void naoDeixaAdicionarItemEmOrdemFinalizada() {
        Cliente cliente = new Cliente("Diego", "333.333.333-33", TipoCliente.COMUM);
        OrdemServico ordem = new OrdemServico(4, cliente, veiculo);
        ordem.adicionarItem(new Revisao(1));
        ordem.finalizar();

        assertEquals(StatusOrdem.FINALIZADA, ordem.getStatus());
        assertThrows(OperacaoInvalidaException.class, () -> ordem.adicionarItem(new Revisao(1)));
    }

    @Test
    void cancelarAntesDeFinalizarFuncionaNormalmente() {
        Cliente cliente = new Cliente("Elis", "444.444.444-44", TipoCliente.COMUM);
        OrdemServico ordem = new OrdemServico(5, cliente, veiculo);
        ordem.adicionarItem(new Revisao(1));
        ordem.cancelar();

        assertTrue(ordem.getStatus() == StatusOrdem.CANCELADA);
    }
}
