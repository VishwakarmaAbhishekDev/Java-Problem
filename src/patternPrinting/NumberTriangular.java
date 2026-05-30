package patternPrinting;

public class NumberTriangular {
	
	public static void main(String[] args) {
		
		
//		NumberTriangular
		
		int n = 5;
		
		for(int i = 1; i <= n; i ++) {
			
			for(int j = n - i; j >= 1; j--) {
				
				System.out.print(" ");
				
			}
			
			for(int k = 1; k <= i; k++) {
				
				System.out.print(i+" ");
				
			}
			
			System.out.println();
		}
			
		
	}

}
