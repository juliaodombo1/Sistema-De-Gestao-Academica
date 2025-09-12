/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.time.LocalDate;

public class Aluno extends Pessoa {
    private String numeroMatricula;
    private int anoIngresso;
    private String curso;
    private String tipoAluno; // Bolseiro ou Não Bolseiro

    public Aluno(String nome, int idade, LocalDate dataNascimento, String numeroMatricula,
                 int anoIngresso, String curso, String tipoAluno) {
        super(nome, idade, dataNascimento);
        this.numeroMatricula = numeroMatricula;
        this.anoIngresso = anoIngresso;
        this.curso = curso;
        this.tipoAluno = tipoAluno;
    }

    // Getters e Setters
    public String getNumeroMatricula() { return numeroMatricula; }
    public void setNumeroMatricula(String numeroMatricula) { this.numeroMatricula = numeroMatricula; }

    public int getAnoIngresso() { return anoIngresso; }
    public void setAnoIngresso(int anoIngresso) { this.anoIngresso = anoIngresso; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public String getTipoAluno() { return tipoAluno; }
    public void setTipoAluno(String tipoAluno) { this.tipoAluno = tipoAluno; }

    @Override
    public String exibirInfo() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", dataNascimento=" + dataNascimento +
                ", numeroMatricula='" + numeroMatricula + '\'' +
                ", anoIngresso=" + anoIngresso +
                ", curso='" + curso + '\'' +
                ", tipoAluno='" + tipoAluno + '\'' +
                '}';
    }
}
