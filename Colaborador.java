/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemaescolar;

/**
 *
 * @author Micaelle Feitosa
 */
public class Colaborador {
   // atributos (caracteristicas do colaborador)
    private String nome;
    private String cpf;
    private int idade;
    private String genero;
    private String cargo;
    private double salario;
    private String escalaDeTrabalho; 
    
    public Colaborador(String nome, String cpf, int idade, String genero, String cargo, double salario, String escalaDeTrabalho) {
    this.nome = nome;
    this.cpf = cpf;
    this.idade = idade;
    this.genero = genero;
    this.cargo = cargo;
    this.salario = salario; 
    this.escalaDeTrabalho = escalaDeTrabalho;    
}
    // onde irá ler os dados do colaborador
    public String  getNome() {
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
    public String getCargo() {
        return cargo;
    }
    public double getSalario() {
        return salario;
    }
    public String getEscalaDeTrabalho() {
        return escalaDeTrabalho;
    }
    // ações (metodos)
    // verificar a escala do  colaborador
    public void verificarEscalaDeTrabalho() {
        System.out.println("Escala de trabalho de " + nome + ": " + escalaDeTrabalho);
}
    // bater ponto
    public void baterPonto() {
        System.out.println(nome + " bateu o ponto.");
    }
    }