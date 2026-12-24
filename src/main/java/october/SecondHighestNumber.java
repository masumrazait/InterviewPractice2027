package october;

public class SecondHighestNumber {
	public static void main(String[] args) {
		int f = Integer.MIN_VALUE;
		int s = Integer.MIN_VALUE;
		for (int num = 0; num <= 101; num++) {
			if (num > f) {
				s = f;
				f = num;
			} else if (num > f && s != f) {
				s = num;
			}
		}
		System.out.println(s);
	}
}
