package october;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterCounts {
	public static void main(String[] args) {
		String str = "simmimasum";
		Map<Character, Integer> charc = new LinkedHashMap<Character, Integer>();
		for (char c : str.toCharArray()) {
			if (charc.containsKey(c)) {
				charc.put(c, charc.get(c) + 1);
			} else {
				charc.put(c, 1);
			}
		}
		System.out.println(charc);
	}
}
