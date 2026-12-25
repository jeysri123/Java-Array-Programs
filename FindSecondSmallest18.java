package elevenToTwenty;

public class FindSecondSmallest18 {
	
	void secondSmallest() {
		
		int [] arr= {5,2,4,67,8,2,0,-1,-78};
		
		int Small=arr[0];
		int secSmall=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			
			if(arr[i]<Small) {
				secSmall=Small;
				Small=arr[i];
				
			}
			else if(arr[i]<secSmall && arr[i]!=Small) {
				secSmall=arr[i];
			}
			
		}
		
		System.out.println("Second Smallest Number : "+secSmall);
	}



}