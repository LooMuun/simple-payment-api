package com.unifor.br.pagamento_api;

import com.unifor.br.pagamento_api.Contex.PagamentoContexto;
import com.unifor.br.pagamento_api.factories.PagamentoFactorie;
import com.unifor.br.pagamento_api.interfaces.PagamentoStrategy;
import com.unifor.br.pagamento_api.pagamentoException.PagamentoException;
import com.unifor.br.pagamento_api.strategies.CardPagamento;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PagamentoApiApplication {

	public static void main(String[] args) {

		System.out.println("Aplicação iniciou");


		SpringApplication.run(PagamentoApiApplication.class, args);

		try {
			//Pagamento com cartão de credito
			PagamentoStrategy cardPagamento = PagamentoFactorie.criarPagamento(
					"credito",
					"1234567891234567",
					"123",
					"Antonia",
					"12/31"
					);
			//Execução do pagamento por cartão
			PagamentoContexto contexto1 = new PagamentoContexto(cardPagamento);
			contexto1.executarpagamento(55.20);

			//Pagamento via pix
			PagamentoStrategy pixPagamento = PagamentoFactorie.criarPagamento(
					"pix",
					"1253698547hsgstgtst-52336544",
					"Jainson dias"
			);
			//Execução do pagamento por PIX
			PagamentoContexto contexto2 = new PagamentoContexto(pixPagamento);
			contexto2.executarpagamento(2455.56);

			//Pagamento via Boleto
			PagamentoStrategy boletoPagamento = PagamentoFactorie.criarPagamento(
					"boleto",
					"6129874621983467",
					"Henrique",
					"João Paulo",
					"14/12"
			);
			//Execução do pagamento por Boleto
			PagamentoContexto contexto3 = new PagamentoContexto(boletoPagamento);
			contexto3.executarpagamento(1234.56);


		} catch (PagamentoException e) {
			System.out.println(" Erro "+e.getMessage());;
		}
	}

}
