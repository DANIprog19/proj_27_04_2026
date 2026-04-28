package org.example;

import java.util.PriorityQueue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PriorityQueue<Chamado> filaAtendimento = new PriorityQueue<>();

        filaAtendimento.add(new Chamado("Computador não liga",5));
        filaAtendimento.add(new Chamado("Erro no sistema",4));
        filaAtendimento.add(new Chamado("Troca de senha",1));
        filaAtendimento.add(new Chamado("Internet lenta",3));
        filaAtendimento.add(new Chamado("Instalação de Software",2));

        System.out.println("=========Ordem de atendimento=========");

        while(!filaAtendimento.isEmpty()){
            Chamado atual = filaAtendimento.poll();
            System.out.println("Atendendo: " + atual.descricao + " [Prioridade: " + atual.prioridade + "]");
        }


    }
}
