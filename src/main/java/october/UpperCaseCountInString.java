package october;

public class UpperCaseCountInString {
	public static void main(String[] args) {
		String str = "MasUMrAzA";
		int count = 0;
		System.out.print("capital latter is : ");
		for (char c : str.toCharArray()) {
			if (Character.isUpperCase(c)) {
				System.out.print(c);
				count++;
			}
		}
		System.out.println("\nTotal capital letter is: " + count);
	}

}
