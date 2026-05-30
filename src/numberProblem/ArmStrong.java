package numberProblem;

public class ArmStrong {
	
	public static void main(String[] args) {
		
		int num = 1634;
		
		int orignal = num;
		
		double last , sum = 0;
		int count = 0;
		
		
		while(num != 0) {
			
			num /= 10;
			
			count++;
		}
			
		
		num = orignal;
		
		while(num != 0) {
			
			last = num % 10;
			
			sum = sum + Math.pow(last, count);
			
			num /= 10;
			
		}
		
		if(orignal == sum) {
			
			System.out.println("Arm Strong");
			
		}else {
			
			System.out.println("not Arm strong");
			
		}
		
	}

}
