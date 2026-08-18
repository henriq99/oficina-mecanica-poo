package com.oficina.desconto;

import com.oficina.model.TipoCliente;

/** Resolve qual política de desconto usar de acordo com o tipo do cliente. */
public final class Descontos {

    private static final PoliticaDesconto SEM_DESCONTO = new SemDesconto();
    private static final PoliticaDesconto DESCONTO_VIP = new DescontoVip();

    private Descontos() {
    }

    public static PoliticaDesconto paraTipo(TipoCliente tipo) {
        return tipo == TipoCliente.VIP ? DESCONTO_VIP : SEM_DESCONTO;
    }
}
