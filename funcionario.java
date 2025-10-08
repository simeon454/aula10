package aula10;

public class Administrador extends funcionario {
    private int cra;

    // ✅ Construtor (sem void)
    public Administrador(String nome, String matricula, double salario, String telefone, String endereco, String dataNascimento, int cra) {
        super(nome, matricula, salario, telefone, endereco, dataNascimento);
        this.cra = cra;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("CRA: " + cra);
    }
}
