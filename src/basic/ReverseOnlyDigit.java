package basic;

public class ReverseOnlyDigit {

	public static void main(String[] args) {
		String s="a1b2c4d3";
		char[] carr=s.toCharArray();
		int i=0;
		int j=s.length()-1;
		while(i<j) {
			if(!Character.isDigit(carr[i])) {
				i++;
			}else if(!Character.isDigit(carr[j])) {
				j--;
			}else { 
				char temp=carr[j];
				carr[j]=carr[i];
				carr[i]=temp;
				i++;
				j--;
			}
		}
		System.out.println(new String(carr));
	}

}
