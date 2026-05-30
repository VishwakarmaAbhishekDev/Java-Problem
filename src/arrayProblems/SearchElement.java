package arrayProblems;

import java.util.Scanner;

public class SearchElement {
	
	
	public static void main(String[] args) {

		
		Scanner sc = new Scanner(System.in);
		
		int arr[] = {12,24,35,68,42};
		
		System.out.println("Entre element");
		int find = sc.nextInt();
		
		boolean found = false;
		
		for(int i = 0 ; i < arr.length; i++) {
			
		if(arr[i] == find) {
			
		found = true;
		break;
		}
			
		}
		
		if(found) {
			
			System.out.println("present");
			
		}else {
			
			System.out.println("not present");
			
		}
		
		
		sc.close();
		
	}

}
