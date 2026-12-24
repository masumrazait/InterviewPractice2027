package october;

import java.util.LinkedHashSet;
import java.util.Set;

public class UniqueWords {
	public static void main(String[] args) {
		String str = "masum raza delhi patna bihar delhi patna amnour";
		String words[] = str.split(" ");
		Set<String> uniq = new LinkedHashSet<String>();
		System.out.print("Uniq words are: ");
		for (String word : words) {
			uniq.add(word.trim());
		}
		for (String word : uniq) {
			System.out.print(word + " ");
		}
	}
}
