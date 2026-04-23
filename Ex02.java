package pctEx03;

import java.util.Scanner;

public class Ex02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner receba = new Scanner(System.in);
		
		System.out.println("Digite uma string: ");
		String str = receba.nextLine();
		
		String invertida = new StringBuilder(str).toString();
		
		if (str.equals(invertida)) {
			System.out.println("é polindromo");
		} else {
				System.out.println("Não é polindromo");
			}
		receba.close();
	

		
		
		
		
		
		
		
		
		
		
		
		

	}

}
