package Jan1Java;

import java.util.LinkedHashMap;
import java.util.Map;

public class WordCount {
	public static void main(String[] args) {
		String str = "delhi patna bijar amnour patna bihar delhi patna";
		String words[] = str.split(" ");
		Map<String, Integer> charc = new LinkedHashMap<String, Integer>();
		for (String word : words) {
			if (charc.containsKey(word)) {
				charc.put(word, charc.get(word) + 1);
			} else {
				charc.put(word, 1);
			}
		}
		for (String word : charc.keySet()) {
			if (charc.get(word) == 2) {
				System.out.println(word + " " + charc.get(word));
			}
		}
	}
}
