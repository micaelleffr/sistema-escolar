/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaescolar;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Micaelle Feitosa
 */
public class Aluno {
    // atributos (caracteristicas do aluno)
private String nome;
private String cpf;
private int idade;
private String genero;
private String responsavel;
private double[] notas;
private String matricula;
private List<Disciplina> disciplinas;
private Turma turma;

// todo aluno deve ter
public Aluno(String nome, String cpf, int idade, String genero, String responsavel, String matricula) {
    this.nome = nome;
    this.cpf = cpf; 
    this.idade = idade;
    this.genero = genero;
    this.responsavel =  responsavel;
    this.matricula = matricula;
    
    this.notas = new double[4];
    this.disciplinas = new ArrayList<>();
    this.turma = null; // aluno pode começar sem turma
}
// receber dados getters e setters
public String getNome() {
    return nome;
}
public String getCpf() {
    return cpf;
}
public int getIdade() {
    return idade;
}
public String getGenero() {
    return genero;
}
public String getResponsavel() {
    return responsavel;
}
public String getMatricula() {
    return matricula;
}
public double[] getNotas() {
    return notas;
}
public void setNotas(double[] notas) {
    this.notas = notas;
}
public Turma getTurma() {
    return turma;
}
public void setTurma(Turma turma) {
    this.turma = turma;
}
public List<Disciplina> getDisciplinas() {
    return disciplinas;
}
// metodos - ações
// ver suas notas
    public void verSuasNotas() {
        System.out.println("Notas do aluno " + nome + ":");
        for (double n : notas) {
            System.out.println("- " + n);
        }
    }
    // consultar frequências
    public void consultarFrequencias() {
        System.out.println("Consultando frequências do aluno " + nome + "...");
        System.out.println("Frequência consultada (exemplo).");
    }
    // consultar histórico escolar
    public void consultarHistorico() {
        System.out.println("Histórico escolar do aluno " + nome + ":");
        System.out.println("Boletins, notas passadas, aprovações... (exemplo)");
    }
    // consultar comprovante de matrícula
    public void consultarComprovanteMatricula() {
        System.out.println("Comprovante de matrícula:");
        System.out.println("Aluno: " + nome);
        System.out.println("Matrícula: " + matricula);
    }
    // consultar grade
    public void consultarGradeDeHorario() {
        if (turma == null) {
            System.out.println("O aluno " + nome + " ainda não está em nenhuma turma.");
        } else {
            System.out.println("Grade de horário do aluno " + nome + ": " + turma.getHorario());
        }
    }
}