/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividade;

/**
 *
 * @author joaop
 */
public class ProfessorTemporario extends Professor {
    private int duracaoContrato;
    private boolean contratoAtivo;

    public ProfessorTemporario(String nome, String matricula, double salario, int duracaoContrato) {
        super(nome, matricula, salario);
        this.duracaoContrato = duracaoContrato;
        this.contratoAtivo = true;
    }

    public void encerrarContrato() {
        this.contratoAtivo = false;
    }

    @Override
    public void aumentarSalario(double valor) {
        if (contratoAtivo) {
            super.aumentarSalario(valor);
        } else {
            System.out.println("Não é possível dar aumento: contrato encerrado.");
        }
    }
}
