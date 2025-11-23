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
public class Disciplina {
 // atributos (caracteristicas da disciplina)
    private String nome;
    private String horario;
    private List<Professor> professores;
    private List<Turma> turmas;
    private List<Aluno> alunos;
    
    public Disciplina (String nome, String horario) {
        this.nome = nome;
        this.horario = horario;
        this.professores =  new ArrayList<>();
        this.turmas = new ArrayList<>();
        this.alunos = new ArrayList<>();
    }
    // receber dados da disciplina
    public String getNome() {
    return nome;
    }
    public String getHorario() {
        return horario;
    }
    public List<Professor> getProfessores() {
        return professores;
    }
    public List<Turma> getTurmas() {
        return turmas;
    }
    public List<Aluno> getAlunos() {
        return alunos;
    }
// ações (metodos)
    // irá imprimir grade de horario
    public void exibirGradeDeHorario() {
        System.out.println("Horário da disciplina " + nome + ": " + horario);
    }
    // onde vai pegar cada professor dentro da lista e imprimir
    public void exibirProfessores() {
        System.out.println("Professores da disciplina " + nome + ": ");
        for (Professor p : professores) {
            System.out.println("- " + p.getNome());
        }
    }
    
}
    
