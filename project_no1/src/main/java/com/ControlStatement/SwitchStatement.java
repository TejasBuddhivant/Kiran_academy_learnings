package com.ControlStatement;

import java.util.Scanner;


public class SwitchStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a character alphabet");
		
		String word= sc.next();
		word= word.toLowerCase();
		
		switch (word) {
		case "a": {
			
			System.out.println("Character is Vowel");
			break;
			
		}
		
	case "e": {
			
			System.out.println("Character is Vowel");
			break;
			
		}
	
	case "i": {
		
		System.out.println("Character is Vowel");
	}
	
	case "o": {
		
		System.out.println("Character is Vowel");
		break;
		
	}
	case "u": {
		
		System.out.println("Character is Vowel");
		break;
		
	}
		default:
			System.out.println("Unexpected value: " + word);
		}
		
	}

}
