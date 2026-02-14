package com.unifor.br.pagamento_api.interfaces;

import com.unifor.br.pagamento_api.pagamentoException.PagamentoException;

public interface PagamentoStrategy {
    public void pay(double montante) throws PagamentoException;
    public String getPagamentoDatalhes();
}
