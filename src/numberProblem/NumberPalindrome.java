package numberProblem;

public class NumberPalindrome {
	
	public static void main(String[] args) {
		
		int num = 1231;
		int copy = num;
		int sto = 0 ;
		
		
		while(num != 0) {
			
			int last = num % 10;
			
			sto = (sto * 10) + last;
			
			num /= 10;
			
		}
		
		if(copy == sto) {
			
			System.out.println("Palindrome");
			
		}else {
			
			System.out.println("not Palindrome");
			
		}
		
	}

}
