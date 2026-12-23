package elevenToTwenty;

public class FindFrequenceElement13 {
	
	void frequencyElement() {
		int [] arr= {1,3,2,1,5,3,1,3,1,2,4,1,1};
		int target=1;
		int freq=0;
	
		for(int i=0;i<arr.length;i++) {
		  if(arr[i]==target) {
			  freq+=1;
		  }
		}
		System.out.println("Frequency of "+target+" : "+freq);
		
		}

}
