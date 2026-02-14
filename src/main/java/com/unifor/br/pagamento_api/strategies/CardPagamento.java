package com.unifor.br.pagamento_api.strategies;

import com.unifor.br.pagamento_api.interfaces.PagamentoStrategy;
import com.unifor.br.pagamento_api.pagamentoException.PagamentoException;

public class CardPagamento implements PagamentoStrategy {
    private String cardNumber;
    private String ccv;
    private String name;
    private String expiryDate;

    public CardPagamento(String cardNumber, String ccv, String name, String expiryDate) {
        this.cardNumber = cardNumber;
        this.ccv = ccv;
        this.name = name;
        this.expiryDate = expiryDate;
    }

    @Override
    public void pay(double montante) throws PagamentoException {
        if (cardNumber==null || cardNumber.length()!=16){
            throw  new PagamentoException("Numero de cartão de credito invalido! ");
        }

        System.out.println("pagamento de R$"+montante+" realizado com cartão de " +
                "credito "+ cardNumber+ " em nome de "+ name);
    }

    @Override
    public String getPagamentoDatalhes() {
        return "cartão de credito: "+ cardNumber+ " Nome: "+name;
    }
}
