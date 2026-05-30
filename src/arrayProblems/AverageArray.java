package arrayProblems;

public class AverageArray {
	
	public static void main(String[] args) {
		
		int arr[] = {12,2,25,42,31};
		int sum = 0;
		int count = 0;
		double avg;
		
		
		for(int i = 0; i < arr.length; i++) {
			
			count++;
			
			sum += arr[i]; 
			
		}
		
		avg = (double) sum / count;
		
		System.out.println("avg of array "+avg);
		
	}

}
