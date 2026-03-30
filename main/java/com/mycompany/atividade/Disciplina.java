/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade;

/**
 *
 * @author joaop
 */
import java.util.ArrayList;
import java.util.List;

public class Disciplina {
    private String nome;
    private Professor professorResponsavel;
    private List<Aluno> alunos;

    public Disciplina(String nome, Professor professor) {
        this.nome = nome;
        if (professor != null) {
            this.professorResponsavel = professor;
        }
        this.alunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno aluno) {
        if (!alunos.contains(aluno)) {
            alunos.add(aluno);
        }
    }

    public void listarAlunos() {
        System.out.println("Disciplina: " + nome);
        System.out.println("Professor: " + professorResponsavel.getNome());
        for (Aluno a : alunos) {
            System.out.println("- " + a.getNome() + " (Nota: " + a.getNota() + ")");
        }
    }
}