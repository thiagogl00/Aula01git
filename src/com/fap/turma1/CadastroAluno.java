package com.fap.turma1;

public class CadastroAluno {
    private String nome;
    private int idade;
    private String email;

    public CadastroAluno(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    public void printInfo(){
        System.out.printf("\nNome do aluno: %s \nIdade: %d\nE-mail: %s\n",getNome(),getIdade(),getEmail());
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
