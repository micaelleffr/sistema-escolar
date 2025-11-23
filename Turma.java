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
public class Turma {
   // atributos (caracteristicas da turma)
    private String identificador;
    private List<Aluno> alunos;
    private String horario;
    private String local;
    private List<Professor> professores;
    private int limiteAlunos;

public Turma(String identificador, String horario, String local) {
    this.identificador = identificador;
    this.alunos = new ArrayList<>();
    this.horario = horario;
    this.local = local;
    this.professores = new ArrayList<>();
    this.limiteAlunos = 40; //valor fixo
}
// receber dados
   public String getHorario() {
        return horario;
    }
    public String getLocal() {
        return local;
    }
    public String getIdentificador() {
        return identificador;
    }
    public int getLimiteAlunos() {
        return limiteAlunos;
    }
    public List<Aluno> getAlunos(){
        return alunos;
    }
    public List<Professor> getProfessores() {
        return professores;
    }
// ações / metodos
// exibe o limite de alunos
public void definirLimiteDeAlunos(int limiteAlunos) {
    this.limiteAlunos = limiteAlunos;
    System.out.println("Limite de alunos da turma " + identificador + " definido para: " + limiteAlunos);
}
// adiciona um professor na turma
public void inserirProfessorNaTurma(Professor professor) {
    professores.add(professor);
    System.out.println("Professor " + professor.getNome() + " adicionado à turma");
}
// adiciona aluno na turma
public void inserirAlunoNaTurma(Aluno aluno) {
    if (alunos.size() < limiteAlunos) {
        alunos.add(aluno);
        System.out.println("Aluno " + aluno.getNome() + " adicionado a turma " + identificador);
            } else {
        System.out.println("A turma está cheia não é possivel adcionar nenhum aluno!");
    }
}
// remover professor
public void removerProfessorDaTurma(Professor professor) {
    professores.remove(professor);
    System.out.println("Professor " + professor.getNome() + " foi removido da turma: " + identificador);
}
// remover aluno
public void removerAlunoDaTurma(Aluno aluno) {
    alunos.remove(aluno);
    System.out.println("Aluno " + aluno.getNome() + " foi removido da turma " + identificador);
}
}
