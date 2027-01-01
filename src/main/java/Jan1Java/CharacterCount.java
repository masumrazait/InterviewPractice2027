package Jan1Java;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterCount {
	public static void main(String[] args) {
		String str = "masumrazadel  hibasantpurbangla";
		Map<Character, Integer> charc = new LinkedHashMap<Character, Integer>();
		for (char c : str.toCharArray()) {
			// skip the spaces
			if (c == ' ') {
				continue;
			}
			if (charc.containsKey(c)) {
				charc.put(c, charc.get(c) + 1);
			} else {
				charc.put(c, 1);
			}
		}
		for (char c : charc.keySet()) {
			if (charc.get(c) == 2) {
				System.out.println(c + " -> " + charc.get(c));
			}
		}
	}
}
