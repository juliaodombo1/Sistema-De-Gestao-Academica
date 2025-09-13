/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author Izilda Dombo
 */


import Model.Turma;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TurmaDAO {

    private static final String ARQUIVO = "turmas.dat";
    private List<Turma> listaTurmas;

    public TurmaDAO() {
        listaTurmas = new ArrayList<>();
        carregar();
    }

    // Retorna todas as turmas
    public List<Turma> getListaTurmas() {
        return listaTurmas;
    }

    // Adiciona uma turma e salva no arquivo
    public void adicionarTurma(Turma turma) {
        listaTurmas.add(turma);
        salvar();
    }

    // Salvar lista de turmas no arquivo
    private void salvar() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            oos.writeObject(listaTurmas);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Carregar lista de turmas do arquivo
    private void carregar() {
        File arquivo = new File(ARQUIVO);
        if (arquivo.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
                listaTurmas = (List<Turma>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
    }
}
