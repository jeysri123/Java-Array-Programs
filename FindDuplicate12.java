package elevenToTwenty;

public class FindDuplicate12 {

	void findDuplicate() {

		int[] arr = { 1, 2, 3, 1, 2 };

		for (int i = 0; i < arr.length - 1; i++) {

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] == arr[j]) {

					System.out.println("Duplicate = " + arr[i]);

				}
			}

		}

	}

}
