package oneToTen;

public class FindMinimum7 {
	
	void min() {
		
		int[] arr= {2,4,7,23,-63,2,6};
		
		int min=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			
			if(min>arr[i]) {
				min=arr[i];
			}
		}
		
		System.out.println(min);
		
	}

}
