package october;

import java.util.Arrays;

public class ArraySorts {
	public static void main(String[] args) {
		int arr[] = { 11, 2, 4, 2343, 654, 235423, 54, 3535, 5454, 35, 74, 543, 4, 55, 6, 342, 789 };
		System.out.println("Number in list :" + Arrays.toString(arr));
		Arrays.sort(arr);
		System.out.println("Sorted in List :" + Arrays.toString(arr));
	}
}
