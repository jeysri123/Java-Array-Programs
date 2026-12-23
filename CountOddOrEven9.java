package oneToTen;

public class CountOddOrEven9 {
	
	void countOddOrEven(){
		
		int[] arr= {2,1,4,3,7,3,8,22,64,12,213};
		
		int odd=0;
		int even=0;
		
		for (int i=0;i<arr.length;i++) {
			if(arr[i]%2==0){
				even+=1;
		}
			else {
				odd+=1;
			}
	    }
		System.out.println("Odd Count : "+odd);
		System.out.println("Even Count : "+even);

	}
}