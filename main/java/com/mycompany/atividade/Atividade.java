/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividade;

/**
 *
 * @author joaop
 */
public class Atividade {

    public static void main(String[] args) {
        ProfessorEfetivo prof1 = new ProfessorEfetivo("Dr. Augusto", "MAT123", 5000.0);
        
        AlunoGraduacao alunoGrad = new AlunoGraduacao("João Silva", "202401", 8.5);
        AlunoPosGraduacao alunoPos = new AlunoPosGraduacao("Maria Oliveira", "202402", 5.5);
        
        Disciplina poo = new Disciplina("Programação Orientada a Objetos", prof1);
        
        poo.adicionarAluno(alunoGrad);
        poo.adicionarAluno(alunoPos);
        
        System.out.println("--- Dados dos Alunos ---");
        alunoGrad.exibirDados();
        System.out.println();
        alunoPos.exibirDados();
        
        System.out.println("\n--- Teste de Ajuste e Validação ---");
        alunoPos.ajustarNota(7.0);
        System.out.println("Nova nota Maria: " + alunoPos.getNota());
        System.out.println("Aprovação Maria: " + alunoPos.verificarAprovacao());
        
        System.out.println("\n--- Lista da Disciplina ---");
        poo.listarAlunos();
        
        System.out.println("\n--- Teste Professor Temporário ---");
        ProfessorTemporario profTemp = new ProfessorTemporario("Carlos Lima", "TEMP99", 3000.0, 6);
        profTemp.encerrarContrato();
        profTemp.aumentarSalario(500.0); 
        System.out.println("Salário Carlos: " + profTemp.getSalario());
    }
}
