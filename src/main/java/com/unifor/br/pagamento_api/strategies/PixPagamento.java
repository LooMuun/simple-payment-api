package com.unifor.br.pagamento_api.strategies;

import com.unifor.br.pagamento_api.interfaces.PagamentoStrategy;
import com.unifor.br.pagamento_api.pagamentoException.PagamentoException;

public class PixPagamento implements PagamentoStrategy {
    private String chavePix;
    private String beneficiario;

    public PixPagamento(String chavePix, String beneficiario) {
        this.chavePix = chavePix;
        this.beneficiario = beneficiario;
    }

    @Override
    public void pay(double montante) throws PagamentoException {
        if (chavePix==null || chavePix.isEmpty()){
            throw new PagamentoException(" Chave pix invalido! ");
        }

        System.out.println("Pagamento de R$" +montante+ " realizado via pix "+chavePix+ " para "+beneficiario);
    }

    @Override
    public String getPagamentoDatalhes() {
        return "Pix: chave "+chavePix+ " Beneficiario: "+beneficiario;
    }
}
