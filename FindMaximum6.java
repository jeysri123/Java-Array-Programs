package oneToTen;

public class FindMaximum6 {

	void max() {
		
		int[] arr= {-4,-5,-3,-65,-67,-22,-8};
		
		int max=arr[0];
		for(int i=1;i<arr.length;i++) {
			
			if(max<arr[i]) {
				max=arr[i];
			}
		}
		
		System.out.println(max);
	}
	
	
}
