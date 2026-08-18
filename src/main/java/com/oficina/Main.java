package com.oficina;

import com.oficina.exception.EstoqueInsuficienteException;
import com.oficina.exception.OrdemNaoEncontradaException;
import com.oficina.model.Cliente;
import com.oficina.model.Peca;
import com.oficina.model.TipoCliente;
import com.oficina.model.Veiculo;
import com.oficina.model.servico.Reparo;
import com.oficina.model.servico.Revisao;
import com.oficina.model.servico.TrocaOleo;
import com.oficina.ordem.OrdemServico;

import java.text.NumberFormat;
import java.util.Locale;

public class Main {

    private static final Locale PT_BR = new Locale.Builder().setLanguage("pt").setRegion("BR").build();
    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(PT_BR);

    public static void main(String[] args) {
        Oficina oficina = new Oficina("Oficina do Zé");

        Cliente maria = new Cliente("Maria Ferreira", "111.222.333-44", TipoCliente.VIP);
        Cliente joao = new Cliente("João Souza", "555.666.777-88", TipoCliente.COMUM);
        oficina.cadastrarCliente(maria);
        oficina.cadastrarCliente(joao);

        Veiculo carroDaMaria = new Veiculo("ABC1D23", "Honda Civic", 2019, 58000);
        Veiculo carroDoJoao = new Veiculo("XYZ9K87", "Fiat Argo", 2021, 21000);
        maria.adicionarVeiculo(carroDaMaria);
        joao.adicionarVeiculo(carroDoJoao);

        oficina.getEstoque().adicionar(new Peca("Filtro de óleo", 35.0, 10));
        oficina.getEstoque().adicionar(new Peca("Pastilha de freio", 89.90, 8));
        oficina.getEstoque().adicionar(new Peca("Correia dentada", 145.0, 3));

        try {
            processarOrdemDaMaria(oficina, maria, carroDaMaria);
            processarOrdemDoJoao(oficina, joao, carroDoJoao);
        } catch (EstoqueInsuficienteException | OrdemNaoEncontradaException e) {
            System.out.println("Deu ruim ao processar as ordens: " + e.getMessage());
            return;
        }

        imprimirResumo(oficina);
    }

    private static void processarOrdemDaMaria(Oficina oficina, Cliente maria, Veiculo carro)
            throws EstoqueInsuficienteException, OrdemNaoEncontradaException {
        OrdemServico ordem = oficina.abrirOrdem(maria, carro);
        ordem.iniciarAndamento();

        ordem.adicionarItem(new TrocaOleo(TrocaOleo.TipoOleo.SINTETICO, 4));
        ordem.adicionarItem(oficina.getEstoque().retirar("Filtro de óleo", 1));
        ordem.adicionarItem(new Revisao(2));

        ordem.finalizar();

        OrdemServico buscada = oficina.buscarOrdem(ordem.getId());
        imprimirNota(buscada);
    }

    private static void processarOrdemDoJoao(Oficina oficina, Cliente joao, Veiculo carro)
            throws EstoqueInsuficienteException, OrdemNaoEncontradaException {
        OrdemServico ordem = oficina.abrirOrdem(joao, carro);
        ordem.iniciarAndamento();

        ordem.adicionarItem(new Reparo("Reparo no sistema elétrico (farol baixo não acende)", 1.5, 40.0));
        ordem.adicionarItem(oficina.getEstoque().retirar("Pastilha de freio", 4));

        ordem.finalizar();

        imprimirNota(oficina.buscarOrdem(ordem.getId()));
    }

    private static void imprimirNota(OrdemServico ordem) {
        System.out.println("===== Ordem de serviço #" + ordem.getId() + " =====");
        System.out.println("Cliente : " + ordem.getCliente());
        System.out.println("Veículo : " + ordem.getVeiculo());
        System.out.println("Status  : " + ordem.getStatus());
        System.out.println("Itens:");
        ordem.getItens().forEach(item ->
                System.out.printf("  - %-45s %10s%n", item.getDescricao(), MOEDA.format(item.calcularCusto())));

        System.out.println("---------------------------------------------");
        System.out.println("Valor bruto: " + MOEDA.format(ordem.calcularValorBruto()));
        System.out.println("Valor final: " + MOEDA.format(ordem.calcularValorFinal()));
        System.out.println();
    }

    private static void imprimirResumo(Oficina oficina) {
        double faturamento = oficina.getOrdens().stream()
                .mapToDouble(OrdemServico::calcularValorFinal)
                .sum();

        System.out.println("===== Resumo da " + oficina.getNome() + " =====");
        System.out.println("Clientes cadastrados : " + oficina.getClientes().size());
        System.out.println("Ordens processadas   : " + oficina.getOrdens().size());
        System.out.println("Faturamento total     : " + MOEDA.format(faturamento));
    }
}
