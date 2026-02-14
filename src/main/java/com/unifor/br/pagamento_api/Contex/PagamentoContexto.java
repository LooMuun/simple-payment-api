package com.unifor.br.pagamento_api.Contex;

import com.unifor.br.pagamento_api.interfaces.PagamentoStrategy;
import com.unifor.br.pagamento_api.pagamentoException.PagamentoException;

public class PagamentoContexto {
    private PagamentoStrategy pagamentoStrategy;

    public PagamentoContexto(PagamentoStrategy pagamentoStrategy) {
        this.pagamentoStrategy = pagamentoStrategy;
    }

    public  void executarpagamento(double montante){
        try {
            pagamentoStrategy.pay(montante);
        } catch (PagamentoException e) {
            System.out.println(" Erro ao efetuar pagamento! ");
        }
    }
}
