package numberProblem;

public class PrimeNumber {
	
	public static void main(String[] args) {
		
		int num = 6;
		boolean value = true;
		
	if(num <= 1) {
		
		System.out.println("not prime");
		return;
		
	}else {
		
		for(int i = 2 ; i < Math.sqrt(num); i++) {
			
			if(num % i == 0) {
				
				value = false;
				break;
				
			}
			
			
		}
		
		
	}
	
	if(value) {
		
		System.out.println("prime");
		
	}else{
		
		System.out.println("not prime");
		
	}
		
		
	}

}
