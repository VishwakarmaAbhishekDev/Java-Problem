package arrayProblems;

public class SumOfArray {
	
	public static void main(String[] args) {
		
//		sum of array
		
		int sum = 0;
		
		int arr[] = {12,42,41,32,25};
		
		for(int i = 0; i < arr.length; i++) {
			
			sum += arr[i];
			
		}
		
		System.out.println("Total sum "+sum);
		
	}

}
