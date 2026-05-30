package calculator;

import java.util.Scanner;

public class MarkCalculator {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Your Hindi Mark");
		int hindi = sc.nextInt();
		
		System.out.println("Enter Your Mark");
		int english = sc.nextInt();
		
		System.out.println("Enter Your Mark");
		int physics = sc.nextInt();
		
		System.out.println("Enter Your Mark");
		int chemistry = sc.nextInt();
		
		System.out.println("Enter Your Mark");
		int biology = sc.nextInt();
		
		int sum = hindi + english + physics + chemistry + biology;
		
		System.out.println("Total is :"+sum);
		
		double percentage = (sum / 500.0) * 100;
		
		System.out.printf("%.2f",percentage);
		System.out.println();
		
		if(percentage > 80) {
				
			System.out.println("grade A");
			
		}else if(percentage > 70) {
			
			System.out.println("grade B");
						
		}else if(percentage > 50) {
			
			System.out.println("grade C");
			
		}else if(percentage > 40) {
			
			System.out.println("grade D");
						
		}else {
			
			System.out.println("fail");
			
		}
		
		
		
		sc.close();
		
	}

}
