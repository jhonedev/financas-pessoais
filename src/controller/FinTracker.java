package controller;

import model.Transacao;

import java.util.ArrayList;
import java.util.List;

public class FinTracker {

    private List<Transacao> transacoes;

    public FinTracker() {
        this.transacoes = new ArrayList<>();
    }

    public boolean estaVazia() {
        return transacoes.isEmpty();
    }

    public void adicionarTransacao(Transacao transacao){
        transacoes.add(transacao);
    }

    public void listarTransacoes(){

        if (transacoes.isEmpty()){
            System.out.println("Nenhuma transação foi realizada");
            return;
        }

        for (int i = 0; i < transacoes.size(); i++) {
            System.out.println(i + " - " + transacoes.get(i));
        }
    }

    public void removerTransacao(int indice){

        if (indice >= 0 && indice < transacoes.size()){
            transacoes.remove(indice);
            System.out.println("Transação removida com sucesso!");
        }else {
            System.out.println("Índice inválido");
        }
    }

    public double calcularSaldoTotal(){
        double saldo = 0;

        for (Transacao transacao : transacoes) {
            if (transacao.isEhReceita()){
                saldo += transacao.getValor();
            }else {
                saldo -= transacao.getValor();
            }
        }
        return saldo;
    }


}
