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
public class Professor {
    // atributos (caracteristicas do professor)
   private String nome;
   private String cpf;
   private  int idade;
   private String genero;
   private double salario;
   private final List<Disciplina> disciplinas;
   private List<Turma> turmas;
   private List<Aluno> alunos;
   private Turma turma;
   
   // todo professor tem que ter:
   public Professor(String nome, String cpf, int idade, String genero, double salario) {
       this.nome = nome;
       this.cpf = cpf;
       this.idade = idade;
       this.genero =  genero;
       this.salario = salario;
       this.disciplinas = new ArrayList<>();
       this.turmas = new ArrayList<>();
       this.alunos = new ArrayList<>();
   }
   
   // receber dados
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
   public double getSalario() {
       return salario;
   }
   public List<Turma> getTurmas() {
       return turmas;
   }
   public List<Disciplina> getDisciplinas() {
       return disciplinas;
   }
   public List<Aluno> getAlunos() {
       return alunos;
   }
    public void setTurma(Turma turma) {
        this.turma = turma;
    }

    public Turma getTurma() {
        return this.turma;
    }
   
   // metodos / ações
   // onde vai verificar disciplinas
   public void verificarDisciplinas() {
       System.out.println("Disciplinas do professor " + nome + ": ");
       for (Disciplina d : disciplinas) {
           System.out.println("- " + d.getNome());
       }
   }
   // inserir nota dos alunos
   public void inserirNotas(Aluno aluno, double[] notas) {
       aluno.setNotas(notas);
       System.out.println("Notas inseridas para o aluno: " + aluno.getNome());
   }
   // colocar presença
   public void colocarPresenca(Aluno aluno) {
       System.out.println("Presença registrada para o aluno " + aluno.getNome());
          }
   // verificar cronograma das disciplinas
   public void verificarCronogramaDasDisciplinas() {
       System.out.println("Cronograma das disciplinas do professor " + nome + ": " );
       for (Disciplina d : disciplinas) {
           System.out.println("- Disciplina: " +  d.getNome() + " | Horário: " + d.getHorario());
       }
       }
   // verificar presença do aluno
   public void verificarPresenca(Aluno aluno) {
       System.out.println("Verificando presença do aluno " + aluno.getNome());
       System.out.println("Presença consultada...");
          }
   // definir situação academica do aluno
   public void definirSituacaoAcademica(Aluno aluno) {
       double soma = 0;
       for (double n : aluno.getNotas()) {
           soma += n;
       }
       double media = soma / aluno.getNotas().length;
       
       if (media >= 7) {
           System.out.println("Aluno " + aluno.getNome() + " está APROVADO!");
       } else { System.out.println("Aluno " + aluno.getNome() + " está REPROVADO!");
   }
}   
}