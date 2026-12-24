package october;

import java.util.HashMap;
import java.util.Map;

public class StringCompress {
	public static void main(String[] args) {
		String str = "aaaaabbbs";
		String result = "";
		Map<Character, Integer> charc = new HashMap<Character, Integer>();
		for (char c : str.toCharArray()) {
			if (charc.containsKey(c)) {
				charc.put(c, charc.get(c) + 1);
			} else {
				charc.put(c, 1);
			}
		}
		for (Map.Entry<Character, Integer> entry : charc.entrySet()) {
			result = result + entry.getKey() + entry.getValue();
		}
		System.out.println(result);
	}
}
