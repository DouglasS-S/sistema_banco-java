package Aula05;

public class Main {

	public static void main(String[] args) {
		
		ContaBanco p1 = new ContaBanco();
		p1.setNumConta(1111);
		p1.setDono("Douglas");
		p1.abrirConta("CC");
		
		ContaBanco p2 = new ContaBanco();
		p2.setNumConta(2222);
		p2.setDono("Eduardo");
		p2.abrirConta("CP");
		
		p2.depositar(4000);
		p2.sacar(5000);
		
		
		p1.estadoAtual();
		p2.estadoAtual();

	}

}
