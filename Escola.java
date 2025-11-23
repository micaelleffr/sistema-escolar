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
public class Escola {
    // atributos (caracteristicas da escola)
    private String nome;
    private String diretor;
    private List<Professor> professores;
    private List<Turma> turmas;
    private List<Aluno> alunos;
    private List<Colaborador> colaboradores;
    
    // onde eu irei estar reproduzindo o molde
    public Escola(String nome, String diretor) {
        this.nome =  nome;
        this.diretor = diretor;
        this.professores = new ArrayList<>();
        this.turmas = new ArrayList<>();
        this.alunos = new ArrayList<>();
        this.colaboradores = new ArrayList<>();
    }
    // ações (metodos)
  // onde vai matricular o aluno
    public void matricularAluno(Aluno aluno) { //recebe o aluno
        alunos.add(aluno); //adiciona a lista
        System.out.println("Aluno matriculado: " + aluno.getNome()); // imprime a mensagem
    }
    // remover o aluno da lista e imprimir a ação
    public void expulsarAluno(Aluno aluno) {
        alunos.remove(aluno);
        System.out.println("Aluno expulso: " + aluno.getNome());
    }
    // onde o aluno vai ser orientado
    public void orientarAluno(Aluno aluno) {
        System.out.println("Orientando o aluno: " + aluno.getNome());
    }
    // contratar professor
    public void contratarProfessor(Professor professor) {
        professores.add(professor);
        System.out.println("Professor contratado: " + professor.getNome());
    }
    // demitir professor
    public void demitirProfessor(Professor professor) {
        professores.remove(professor);
        System.out.println("Professor demitido: " + professor.getNome());
    }
// onde o professor será suspenso
public void suspenderProfessor(Professor professor) {
    System.out.println("Professor suspenso: " + professor.getNome());
}
// contratar funcionario para escola
public void contratarColaborador(Colaborador colaborador) {
    colaboradores.add(colaborador);
    System.out.println("Colaborador contratado: " + colaborador.getNome());
}
// demitir funcionario
public void demitirColaborador(Colaborador colaborador) {
    colaboradores.remove(colaborador);
    System.out.println("Colaborador demitido: " + colaborador.getNome());
}
// suspender colaborador
public void suspenderColaborador(Colaborador colaborador) {
System.out.println("Colaborador suspenso: " + colaborador.getNome());
}
// definir escala do colaborador (vou passar qual o colaborador e qual sua escala e imprimir isso)
public void definirEscalaDoColaborador(Colaborador colaborador, String escala) {
    System.out.println("Escala do colaborador " + colaborador.getNome() + ": " + escala);
}
}
