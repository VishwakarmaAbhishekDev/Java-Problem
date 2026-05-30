package calculator;

import java.util.Scanner;

public class SimpleCalculator {
	public static void main(String[] args) {
		
		

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first number");
		int num1 = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter action Operator");
		String ch = sc.next();
		
		System.out.println("Enter second number");
		int num2 = sc.nextInt();
		
		
		switch(ch){
		
		case "+":
			System.out.println(num1 + num2);
			break;
			
		case "-":
			System.out.println(num1 - num2);
			break;
			
		case "*":
			System.out.println(num1 * num2);
			break;
			
		case "%":
			System.out.println(num1 % num2);
			break;
			
		case "/":
			if(num2 != 0) {
				
				System.out.println(num1 / num2);
			}
			
			else {
				
				System.out.println("cannot divide by zero");
			}
			
			break;
			
			default:
				System.out.println("Select valid operator");
		
		
		}
		
		sc.close();
		
	
		
	}

}
