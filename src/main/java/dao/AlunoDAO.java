package dao;

import java.util.ArrayList;
import model.Aluno;

public class AlunoDAO {

    // Usar static para que a classe Aluno possa acessar SEM INSTANCIAR OBJETOS
    private static ArrayList<Aluno> minhaLista = new ArrayList<>();

    public static ArrayList<Aluno> getMinhaLista() {
        return minhaLista;
    }

    public static void setMinhaLista(ArrayList<Aluno> minhaLista) {
        AlunoDAO.minhaLista = minhaLista;
    }
}
    
