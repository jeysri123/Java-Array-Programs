package oneToTen;

public class SearchAnElement8 {
	
	void findElement() {
		
		int a=10;
		
		int[] arr= {9,3,1,93,66,8,03,3,82,10,10};
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==a) {
				System.out.println("Element is in "+i);
				break;
			}
		}
		
		
		
	}

}
