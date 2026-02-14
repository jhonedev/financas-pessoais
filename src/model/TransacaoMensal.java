package model;

import java.time.LocalDate;

public class TransacaoMensal extends Transacao {

    public TransacaoMensal(String descricao, double valor, boolean ehReceita, LocalDate data) {
        super(descricao, valor, ehReceita, data);
    }

    @Override
    public String toString() {
        return super.toString() + " | (Recorrente mensal)";
    }
}
