/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProfessorRepository {

    private static final String ARQUIVO = "professores.dat";

    // Salva a lista de professores no arquivo
    public static void salvar(List<Professor> professores) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            oos.writeObject(professores);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Carrega a lista de professores do arquivo
    @SuppressWarnings("unchecked")
    public static List<Professor> carregar() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) {
            return new ArrayList<>(); // retorna lista vazia se arquivo não existir
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            return (List<Professor>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}

