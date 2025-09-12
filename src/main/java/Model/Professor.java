/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.time.LocalDate;

public class Professor extends Pessoa {
    private String id;
    private String nivelAcademico;
    private String regime;
    private String disciplina;
    private double salario;
    private String categoria;
    private String contacto;
    private String email;

    public Professor(String nome, int idade, LocalDate dataNascimento, String id,
                     String nivelAcademico, String regime, String disciplina,
                     double salario, String categoria, String contacto, String email) {
        super(nome, idade, dataNascimento);
        this.id = id;
        this.nivelAcademico = nivelAcademico;
        this.regime = regime;
        this.disciplina = disciplina;
        this.salario = salario;
        this.categoria = categoria;
        this.contacto = contacto;
        this.email = email;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNivelAcademico() { return nivelAcademico; }
    public void setNivelAcademico(String nivelAcademico) { this.nivelAcademico = nivelAcademico; }

    public String getRegime() { return regime; }
    public void setRegime(String regime) { this.regime = regime; }

    public String getDisciplina() { return disciplina; }
    public void setDisciplina(String disciplina) { this.disciplina = disciplina; }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getContacto() { return contacto; }
    public void setContacto(String contacto) { this.contacto = contacto; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String exibirInfo() {
        return "Professor{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", dataNascimento=" + dataNascimento +
                ", id='" + id + '\'' +
                ", nivelAcademico='" + nivelAcademico + '\'' +
                ", regime='" + regime + '\'' +
                ", disciplina='" + disciplina + '\'' +
                ", salario=" + salario +
                ", categoria='" + categoria + '\'' +
                ", contacto='" + contacto + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
