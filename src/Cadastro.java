import java.util.ArrayList;
import java.util.List;

public class Cadastro {

    private final List<Aluno> alunos = new ArrayList<>();

    public void cadastrarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public void listarAlunos() {

        if (alunos.isEmpty()) {
            System.out.println("\nNenhum aluno cadastrado.");
            return;
        }

        for (Aluno aluno : alunos) {
            System.out.println(aluno);
        }
    }

    public Aluno buscarPorMatricula(String matricula) {

        for (Aluno aluno : alunos) {

            if (aluno.getMatricula().equals(matricula)) {
                return aluno;
            }

        }

        return null;
    }

    public boolean removerAluno(String matricula) {

        Aluno aluno = buscarPorMatricula(matricula);

        if (aluno != null) {
            alunos.remove(aluno);
            return true;
        }

        return false;
    }

    public int quantidadeAlunos() {
        return alunos.size();
    }

    public boolean matriculaExiste(String matricula) {

        return buscarPorMatricula(matricula) != null;

    }

}