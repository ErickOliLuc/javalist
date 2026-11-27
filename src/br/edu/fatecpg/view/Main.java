package br.edu.fatecpg.view;

import br.edu.fatecpg.controller.AlunoController;
import br.edu.fatecpg.model.Aluno;

public class Main {

    public static void main(String[] args) {

        AlunoController ac = new AlunoController();

        Aluno a1 = new Aluno(10, "ale", "DSM", 5);

        ac.setAluno(a1);
        ac.setAluno(new Aluno(40, "Aline", "ADS", 6));
        ac.setAluno(new Aluno(20, "Ana", "DSM", 1));
        ac.setAluno(new Aluno(80, "Maria", "COMEX", 2));

        System.out.println(ac.GetAluno(2));
        System.out.println(ac.mostrarAlunos());
        
        System.out.println("=== LOCALIZAR ALUNO ===");
        ac.locIndex(20);
        
        System.out.println("\n=== REMOVER ALUNO ===");
        ac.remvAluno(40);
        System.out.println(ac.mostrarAlunos());
        
        System.out.println("=== VIRADA DE SEMESTRE ===");
        ac.viradaSemestre();
        System.out.println(ac.mostrarAlunos());
        
        System.out.println("=== LIMPAR LISTA ===");
        ac.limparLista();
        System.out.println(ac.mostrarAlunos());
        
        System.out.println("Lista limpa!");
    }
}
