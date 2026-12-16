package oneToTen;

public class FindAverage5 {

	void findAverage() {
		
		int [] arr= {90,95,87,88,100};
		int sum=0;
		
		for(int i=0;i<arr.length;i++) {
			
			sum+=arr[i];
			
			
		}
		int averege=sum/arr.length;
		System.out.println("Total : "+sum);
		System.out.println("Average :"+averege);
		
	}
	
}
