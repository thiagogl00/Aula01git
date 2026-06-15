package com.fap.turma1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<CadastroAluno> alunos = new ArrayList<>();

        CadastroAluno aluno1 = new CadastroAluno("Thiago",26,"thiago@gmail.com");
        CadastroAluno aluno2 = new CadastroAluno("Alex",22,"alex@gmail.com");

        alunos.add(aluno1);
        alunos.add(aluno2);

        for(CadastroAluno aluno: alunos){
            aluno.printInfo();
        }

    }
}
