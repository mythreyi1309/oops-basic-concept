package basic;

public class ArithmaticProgression {


	public static void main(String[] args) {
		int[] ap= {2,4,6,8,10,12,16};
		int n=ap.length+1;
		int f=ap[0];
		int l=ap[ap.length-1];
		int cd=(l-f)/(n-1);
		int miss=0;
		
		
		for(int i=0;i<ap.length;i++) {
			int expect=f+(i*cd);
			if(ap[i]!=expect) {
				miss=expect;
				break;
			}
			
		}
		
		  System.out.println("The missing number is "+miss);
		
		
	}

}
