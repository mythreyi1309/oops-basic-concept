package basic;

public class SmallestRepeatingUnit {


	static String patternRepeated(String s) {
		int n=s.length();
		for(int i=1;i<=n;i++) {
			String pat=s.substring(0,i);
			String repeatedpatt=pat.repeat(n/i);
			if(repeatedpatt.equals(s)) {
				return pat;
			}
		}
		return s;
	}
	public static void main(String[] args) {
		System.out.println(patternRepeated("abcabcabc"));
	}

}
