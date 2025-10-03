class Professor extends Pessoa {
    private String especialidadeMusical;

    public Professor(String nome, int idade, String especialidadeMusical) {
        super(nome, idade);
        this.especialidadeMusical = especialidadeMusical;
    }

    public String getEspecialidadeMusical() {
        return especialidadeMusical;
    }

    public void setEspecialidadeMusical(String especialidadeMusical) {
        this.especialidadeMusical = especialidadeMusical;
    }

    // sobrescrita do metodo apresentar (polimorfismo)
    @Override
    public String apresentar() {
        return "Professor: " + getNome() + ", Idade: " + getIdade() +
                ", Especialidade: " + especialidadeMusical;
    }
}
