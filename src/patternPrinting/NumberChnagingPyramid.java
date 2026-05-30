package patternPrinting;

public class NumberChnagingPyramid {
	
	public static void main(String[] args) {
		
//		NumberChnagingPyramid
		
		int n = 5;
		int count = 1;
		
		for(int i = 1; i <= n; i++) {
			
			for(int j = 1; j <= i; j++) {
				
				System.out.print(count+" ");
				count++;
				
			}
			
			
			System.out.println();
		}
		
		
//		zero-one triangle
		
		int num = 5;
			
		for(int i = 1; i <= num; i++) {
			
			for(int j = 1; j <= i; j++) {
				
				if((i+j) % 2 == 0) {
					
					System.out.print(1+" ");
					
				}else {
					
					System.out.print(0+" ");
					
				}
			}
			
			
			System.out.println();
		}
		
		
	}

}
