package com.oficina.ordem;

import com.oficina.desconto.Descontos;
import com.oficina.exception.OperacaoInvalidaException;
import com.oficina.model.Cliente;
import com.oficina.model.Orcavel;
import com.oficina.model.Veiculo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdemServico {

    private final int id;
    private final Cliente cliente;
    private final Veiculo veiculo;
    private final LocalDate dataAbertura;
    private final List<Orcavel> itens = new ArrayList<>();
    private StatusOrdem status = StatusOrdem.ABERTA;

    public OrdemServico(int id, Cliente cliente, Veiculo veiculo) {
        this.id = id;
        this.cliente = cliente;
        this.veiculo = veiculo;
        this.dataAbertura = LocalDate.now();
    }

    public void adicionarItem(Orcavel item) {
        garantirQuePodeEditar();
        itens.add(item);
    }

    public void iniciarAndamento() {
        garantirQuePodeEditar();
        status = StatusOrdem.EM_ANDAMENTO;
    }

    public void finalizar() {
        if (status == StatusOrdem.FINALIZADA || status == StatusOrdem.CANCELADA) {
            throw new OperacaoInvalidaException("ordem #" + id + " já está " + status);
        }
        if (itens.isEmpty()) {
            throw new OperacaoInvalidaException("não dá pra finalizar a ordem #" + id + " sem nenhum item");
        }
        status = StatusOrdem.FINALIZADA;
    }

    public void cancelar() {
        if (status == StatusOrdem.FINALIZADA) {
            throw new OperacaoInvalidaException("ordem #" + id + " já foi finalizada, não pode cancelar");
        }
        status = StatusOrdem.CANCELADA;
    }

    private void garantirQuePodeEditar() {
        if (status == StatusOrdem.FINALIZADA || status == StatusOrdem.CANCELADA) {
            throw new OperacaoInvalidaException(
                    "ordem #" + id + " está " + status + " e não pode mais ser alterada");
        }
    }

    public double calcularValorBruto() {
        double total = 0;
        for (Orcavel item : itens) {
            total += item.calcularCusto();
        }
        return total;
    }

    public double calcularValorFinal() {
        double bruto = calcularValorBruto();
        return Descontos.paraTipo(cliente.getTipo()).aplicar(bruto);
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public StatusOrdem getStatus() {
        return status;
    }

    public List<Orcavel> getItens() {
        return List.copyOf(itens);
    }
}
