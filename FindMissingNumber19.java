package elevenToTwenty;

import java.util.Arrays;

public class FindMissingNumber19 {

	void missingNumber() {

		int[] arr = { 1, 2, 4 };

		Arrays.sort(arr);

		for (int i = 0; i < arr.length - 1; i++) {

			if (arr[i + 1] != arr[i] + 1) {
				System.out.println("Missing Number : " + (arr[i] + 1));
			}

		}
	}
}
