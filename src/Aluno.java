class Aluno extends Pessoa {
    private String instrumento;

    public Aluno(String nome, int idade, String instrumento) {
        super(nome, idade);
        this.instrumento = instrumento;
    }

    public String getInstrumento() {
        return instrumento;
    }

    public void setInstrumento(String instrumento) {
        this.instrumento = instrumento;
    }

    // sobrescrita do metodo apresentar (polimorfismo)
    @Override
    public String apresentar() {
        return "Aluno: " + getNome() + ", Idade: " + getIdade() +
                ", Instrumento: " + instrumento;
    }
}