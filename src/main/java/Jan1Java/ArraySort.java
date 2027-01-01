package Jan1Java;

import java.util.Arrays;

public class ArraySort {
	public static void main(String[] args) {
		int arr[] = { 11, 22, 3, 43, 2, 535, 643, 323, 534, 23, 53, 526, 56, 42, 12, 10 };
		System.out.print("Number in list: " + Arrays.toString(arr));
		Arrays.sort(arr);
		System.out.print("\nSorted in list: " + Arrays.toString(arr));
	}
}
