package aula10;

	public class Engenheiro extends funcionario {
	    private int numCrea;

	    public Engenheiro(String nome, String matricula, double salario, String telefone, String endereco, String dataNascimento, int numCrea) {
	        super(nome, matricula, salario, telefone, endereco, dataNascimento);
	        this.numCrea = numCrea;
	    }

	    @Override
	    public void exibirDados() {
	        super.exibirDados();
	        System.out.println("Número CREA: " + numCrea);
	    }
	}