import java.util.ArrayList;
import java.util.List;

class Curso {
    private String nomeCurso;
    private Professor professorResponsavel;
    private List<Aluno> alunos;

    public Curso(String nomeCurso, Professor professorResponsavel) {
        this.nomeCurso = nomeCurso;
        this.professorResponsavel = professorResponsavel;
        this.alunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public void listarParticipantes() {
        System.out.println("Curso: " + nomeCurso);
        System.out.println(professorResponsavel.apresentar());
        System.out.println("Alunos matriculados:");
        for (Aluno aluno : alunos) {
            System.out.println(" - " + aluno.apresentar());
        }
    }
}
