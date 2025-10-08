package aula10;

	public class administrador extends funcionario {  // Herda de Funcionario
	    private int cra;

	    // ✅ Construtor (sem void)
	    public administrador(String nome, String matricula, double salario, String telefone, String endereco, String dataNascimento, int cra) {
	        super();
	        this.cra = cra;
	    }

	    public void exibirDados() {
	        super.exibirDados();
	        System.out.println("CRA: " + cra);
	    }
	}
