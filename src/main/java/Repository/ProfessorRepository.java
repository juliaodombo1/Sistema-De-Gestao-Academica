/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository;

import Model.Professor;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProfessorRepository {
    private static final String FILE_NAME = "professores.dat";

    // Salvar lista de professores no ficheiro
    public static void salvarProfessores(List<Professor> professores) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(professores);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Carregar lista de professores do ficheiro
    @SuppressWarnings("unchecked")
    public static List<Professor> carregarProfessores() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>(); // retorna lista vazia se ainda não existe
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Professor>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
