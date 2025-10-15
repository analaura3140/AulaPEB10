package aula05Atividades;

public class Horista extends FuncionarioBase {
private double valorHora;
private int quantidadeHoras;

public Horista(long id, String nome, String telefone, int matricula, String endereco, double valorHora, int quantidadeHoras) {
	super (id, nome, telefone, matricula, endereco);
	this.valorHora = valorHora;
	this.quantidadeHoras = quantidadeHoras;
	
}

@Override
public double calculandoSalario() {
	return valorHora*quantidadeHoras;
}
}