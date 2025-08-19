package basic;

public class reversible {

	public static boolean isReversible(int n) {
		int k=n;
		int r=0;
		for(;n!=0;n=n/10) {
			int d=n%10;
			r=r*10+d;
		}
		
		int sum=r+k;
		for(;sum!=0;sum=sum/10) {
			int h=sum%10;
			if(h%2==0) {
				return false;
			}
		}
		
		return true;
	}
	
	public static void main(String[] args) {
		int k=22;
		System.out.println(isReversible(k));
	}

}
