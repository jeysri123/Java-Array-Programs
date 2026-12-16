package oneToTen;

public class FindSum4 {
	
	void sumOfArray() {
		
		int[] array= {1,5,6,1};
		
		int sum=0;
		
		for(int i=0;i<array.length;i++) {
			
			sum+=array[i];
		}
		System.out.println(sum);
	}

}
