package oneToTen;

public class CountPositivenegative10 {
	
	void countPositiveNegative() {
		
		int[] arr= {7,2,-8,10,-3,-8,102,-282,0};
		
		int pos=0;
		int neg=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>=0) {
				pos+=1;
			}else {
				neg+=1;
			}
		}
		System.out.println("Positive :"+pos);
		System.out.println("Negative :"+neg);
		
	}

}
