public class Main {
    public static void main(String[] args) {
        Professor prof = new Professor("Carlos", 40, "Piano");
        Aluno aluno1 = new Aluno("Fernanda", 18, "Violão");
        Aluno aluno2 = new Aluno("Lucas", 20, "Bateria");

        Curso curso = new Curso("Música Popular", prof);
        curso.adicionarAluno(aluno1);
        curso.adicionarAluno(aluno2);

        curso.listarParticipantes();
    }
}
