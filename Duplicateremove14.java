package elevenToTwenty;

public class Duplicateremove14 {

	void removeDuplicate() {
		// TODO Auto-generated method stub
		
		int[] arr= {10,20,40,30,20,30,30,30};
		
		for(int i = 0; i < arr.length; i++) {

		    boolean flag = true;

		    for(int j = i-1; j >=0; j--) {

		        if(arr[i] == arr[j]) {
		            flag = false;
		        }
		    }

		    if(flag) {
		        System.out.println(arr[i]);
		    }
		}
		
	}

}
