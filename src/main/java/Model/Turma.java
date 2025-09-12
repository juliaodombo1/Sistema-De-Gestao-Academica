/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Juliao Dombo
 */

import java.util.List;
import java.util.ArrayList;

public class Turma {
    private String codigo;         // Ex: T01, INF-2A
    private String nome;           // Nome da turma
    private String curso;          // Curso associado
    private int ano;               // Ano da turma
    private List<Aluno> alunos;    // Lista de alunos
    private List<Professor> professores; // Professores associados

    public Turma(String codigo, String nome, String curso, int ano) {
        this.codigo = codigo;
        this.nome = nome;
        this.curso = curso;
        this.ano = ano;
        this.alunos = new ArrayList<>();
        this.professores = new ArrayList<>();
    }

    // Getters e Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public List<Aluno> getAlunos() { return alunos; }
    public List<Professor> getProfessores() { return professores; }

    // Métodos principais
    public void adicionarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public void removerAluno(Aluno aluno) {
        alunos.remove(aluno);
    }

    public void adicionarProfessor(Professor professor) {
        professores.add(professor);
    }

    public void removerProfessor(Professor professor) {
        professores.remove(professor);
    }

    // Listar alunos da turma
    public void listarAlunos() {
        System.out.println("Alunos da turma " + nome + ":");
        for (Aluno a : alunos) {
            System.out.println("- " + a.getNome());
        }
    }

    // Listar professores da turma
    public void listarProfessores() {
        System.out.println("Professores da turma " + nome + ":");
        for (Professor p : professores) {
            System.out.println("- " + p.getNome());
        }
    }
}

