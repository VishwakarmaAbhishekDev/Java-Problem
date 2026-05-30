package patternPrinting;

public class PalindromeTriangular {
	
	public static void main(String[] args) {
		
//		PalindromeTriangular
		
		int n = 5;
		
		for(int i = 1; i <= n; i++) {
			
			for(int j = n - i; j >= 1; j--) {
				
				System.out.print(" ");
				
			}
			
			for(int k = i; k >= 1; k--) {
				
				System.out.print(k);
				
			}
			
			for(int j = 2; j <= i; j++) {
				
				System.out.print(j);
				
			}
			
			
			System.out.println();
		}
		
	}
	

}
