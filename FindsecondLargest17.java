package elevenToTwenty;

public class FindsecondLargest17 {
	
	void secondLargest() {
		
		int[] arr= {3,4,6,8,1,2,3,10};
		
		int max=arr[0];
		int secLar=arr[0];
		for(int i=1;i<arr.length;i++) {
			
			if(arr[i]>max) {
				secLar =max;
				max=arr[i];
			}
			
			else if(arr[i] > secLar && arr[i] != max) {
				secLar = arr[i];
		    }
		}
		
		System.out.print("Second Largest " +secLar);
		
	}

}
