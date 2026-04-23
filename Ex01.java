package pctEx02;

import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("quantas letras tem nessa fala: quantas letras tem aqui ?  ");
		String txt = "quantas letras tem aqui ? ";
		System.out.println("o comprimento é de: " + txt.length());
		System.out.println(txt.toUpperCase());
		
		int numVogais = 0;

	     String vogais = "aeiouAEIOU";


	        for (int i = 0; i < txt .length(); i++) {

	        if (vogais.indexOf(txt.charAt(i)) != -1) {

	          numVogais++;


	            }

	        }

	        System.out.println("Número de vogais: " + numVogais);
		
		
		
		
		
		

	}

}
