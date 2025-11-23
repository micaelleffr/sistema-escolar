/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaescolar;

/**
 *
 * @author Micaelle Feitosa
 */
public class Main {
    public static void main(String[] args) {
        // criar escola
        Escola escola = new Escola("Escola Teste", "Diretor Felipe");
        // criar turma
        Turma turma1 = new Turma("1A", "07:30 - 17:40", "Sala 101");
        // criar professor
        Professor prof1 = new Professor("Virginia", "12345678900", 24, "Feminino", 3500);
        // criar aluno
        Aluno aluno1 = new Aluno("Micaelle", "11122233344", 23, "Feminino", "Responsável Rozangela", "M123");
        // criar disciplina
        Disciplina matematica = new Disciplina("Matemática", "07:30 - 08:30");
        // criar colaborador
        Colaborador colab1 = new Colaborador("Pedro", "22233344455", 56, "Masculino", "Secretário", 2500, "08:00 - 16:00");

        // adicionar professor e aluno na turma
        turma1.inserirProfessorNaTurma(prof1);
        turma1.inserirAlunoNaTurma(aluno1);
        aluno1.setTurma(turma1);
        // adicionar disciplina para professor e aluno
        prof1.getDisciplinas().add(matematica);
        aluno1.getDisciplinas().add(matematica);
        // adicionar professor e aluno à disciplina
        matematica.getProfessores().add(prof1);
        matematica.getAlunos().add(aluno1);
        // contratar professor e colaborador na escola
        escola.contratarProfessor(prof1);
        escola.contratarColaborador(colab1);
        // matricular aluno
        escola.matricularAluno(aluno1);
        // chamar alguns métodos para testar
        aluno1.verSuasNotas();
        aluno1.consultarGradeDeHorario();
        prof1.verificarDisciplinas();
        turma1.definirLimiteDeAlunos(50);
        matematica.exibirProfessores();
        colab1.verificarEscalaDeTrabalho();
        prof1.inserirNotas(aluno1, new double[]{8.0, 7.5, 9.0, 6.5});
        prof1.definirSituacaoAcademica(aluno1);
    }
}

