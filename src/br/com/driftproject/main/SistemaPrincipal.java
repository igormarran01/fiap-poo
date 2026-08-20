package br.com.driftproject.main;
import br.com.driftproject.model.*;

public class SistemaPrincipal {

	public static void main(String[] args) {
		
		Carro carro1 = new Carro("Dodge Charger R/T", 1970, "Preto");
		Carro carro2 = new Carro("Toyota Supra MK4", 1993, "Laranja");

		System.out.println("- Projeto Drift -");
		System.out.println("Carro1: " + carro1.modelo + " | Cor: " + carro1.cor + " | Ano: " + carro1.ano);
		System.out.println("Carro2: " + carro2.modelo + " | Cor: " + carro2.cor + " | Ano: " + carro2.ano);
		
		System.out.println();
		
		carro1.abastecer(50);
		carro1.andar(20);
		carro1.andar(100);
		carro1.abastecer(-10);
	}
}