package com.oficina;

import com.oficina.estoque.Estoque;
import com.oficina.exception.EstoqueInsuficienteException;
import com.oficina.model.Peca;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EstoqueTest {

    private Estoque estoque;

    @BeforeEach
    void setUp() {
        estoque = new Estoque();
        estoque.adicionar(new Peca("Filtro de óleo", 35.0, 5));
    }

    @Test
    void retiraQuandoTemQuantidadeSuficiente() throws EstoqueInsuficienteException {
        Peca retirada = estoque.retirar("Filtro de óleo", 3);

        assertEquals(3, retirada.getQuantidade());
        assertEquals(2, estoque.quantidadeDisponivel("Filtro de óleo"));
    }

    @Test
    void lancaExcecaoQuandoNaoTemQuantidadeSuficiente() {
        assertThrows(EstoqueInsuficienteException.class, () -> estoque.retirar("Filtro de óleo", 10));
    }

    @Test
    void lancaExcecaoQuandoPecaNaoExiste() {
        assertThrows(EstoqueInsuficienteException.class, () -> estoque.retirar("Pneu", 1));
    }

    @Test
    void somaQuantidadeAoAdicionarPecaJaExistente() {
        estoque.adicionar(new Peca("Filtro de óleo", 35.0, 4));

        assertEquals(9, estoque.quantidadeDisponivel("Filtro de óleo"));
    }
}
