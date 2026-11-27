package br.edu.fatecpg.controller;

import java.util.ArrayList;
import java.util.List;

import br.edu.fatecpg.model.Aluno;

public class AlunoController {

    private List<Aluno> listaAlunos = new ArrayList<>();

    public void setAluno(Aluno a) {
        listaAlunos.add(a);
    }

    public Aluno GetAluno(int index) {
        return listaAlunos.get(index);
    }

    public String mostrarAlunos() {
        StringBuilder sb = new StringBuilder();

        for (Aluno a : listaAlunos) {
            sb.append(a.toString() + "\n");
        }

        return sb.toString();
    }
    
    public void locIndex (int matricula) {
        for (Aluno a : listaAlunos) {
            if (a.getMatricula() == matricula) {
                System.out.println(a.toString());
            }
        }
    }
    
    public void remvAluno(int index) {
        listaAlunos.remove(index);
    }
    
    public void limparLista() {
    	listaAlunos.clear();
    }
    
    public void viradaSemestre() {
    	for (Aluno a: listaAlunos) {
    		a.setCiclo(a.getCiclo() + 1); 
    	}
    }

}
