package com.unifor.br.pagamento_api.strategies;

import com.unifor.br.pagamento_api.interfaces.PagamentoStrategy;
import com.unifor.br.pagamento_api.pagamentoException.PagamentoException;

public class BoletoPagamento implements PagamentoStrategy{

    private String id;
    private String payer;
    private String receiver;
    private String expiryDate;

    public BoletoPagamento(String id, String payer, String receiver, String expiryDate) {
        this.id = id;
        this.payer = payer;
        this.receiver = receiver;
        this.expiryDate = expiryDate;
    }

    @Override
    public void pay(double montante) throws PagamentoException {
        if (id==null || payer==null || receiver==null){
            throw new PagamentoException("Pagamento falhado, dados do boleto estão invalidos");
        }
        System.out.println("Pagamento de R$"+ montante +
                " via boleto numero "+ id +
                " realizado por "+ payer +
                " para "+ receiver +
                " foi realizado com sucesso");
    }

    @Override
    public String getPagamentoDatalhes() {
        return "ID: "+id+
                "Feito por: "+payer+
                "Para: "+receiver;
    }
}
