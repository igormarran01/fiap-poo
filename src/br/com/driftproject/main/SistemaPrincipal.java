package br.com.driftproject.main;
import br.com.driftproject.model.*;

public class SistemaPrincipal {

	public static void main(String[] args) {
		Carro carro1 = new Carro();
		carro1.modelo = "Dodge Charger R/T";
		carro1.cor = "Preto";
		carro1.ano = 1970;
		
		Carro carro2 = new Carro();
		carro2.modelo = "Toyota Supra MK4";
		carro2.cor = "Laranja";
		carro2.ano = 1993;
		
		System.out.println("- Projeto Drift -");
		System.out.println("Carro1: " + carro1.modelo + " | Cor: " + carro1.cor + " | Ano: " + carro1.ano);
		System.out.println("Carro2: " + carro2.modelo + " | Cor: " + carro2.cor + " | Ano: " + carro2.ano);
	}

}
