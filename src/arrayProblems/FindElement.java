package arrayProblems;

public class FindElement {
	
	
	public static void main(String[] args) {
		
		
//		large element
		
		
		int arr[] = {12,5,71,54,7};
		
		int max = arr[0];
		
		for(int i = 0; i < arr.length; i++) {
			
			if(max < arr[i]) {
			
				max = arr[i];
		
			}
			
		}
		
		System.out.println(" max element "+max);
		
		
//		small element
		
		int min = arr[0];
		
		for(int i = 0; i < arr.length; i++) {
			
			if(min > arr[i]) {
				
				min = arr[i];
				
			}
			
		}

		System.out.println(" small element "+min);
		
	}

}
