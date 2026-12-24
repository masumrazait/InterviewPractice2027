package october;

public class NonRepeating {
	public static void main(String[] args) {
		String str = "simmi";
		System.out.print("Non-Repeating character is : ");
		for (char c : str.toCharArray()) {
			if (str.indexOf(c) == str.lastIndexOf(c)) {
				System.out.print(c);
			}
		}
		System.out.print("\nRepeating character is : ");
		for (char d : str.toCharArray()) {
			if (str.indexOf(d) != str.lastIndexOf(d)) {
				System.out.print(d);
			}
		}
	}

}
