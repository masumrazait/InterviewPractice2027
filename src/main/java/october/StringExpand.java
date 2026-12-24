package october;

public class StringExpand {
	public static void main(String[] args) {
		String str = "a5b3s1";
		String resutl = "";
		for (int i = 0; i < str.length(); i += 2) {
			char c = str.charAt(i);
			int count = Character.getNumericValue(str.charAt(i + 1));
			for (int j = 1; j <= count; j++) {
				resutl = resutl + c;
			}
		}
		System.err.println(resutl);
	}
}
