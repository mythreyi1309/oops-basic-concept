package basic;



public class SecondHighest {

	public static void main(String[] args) {
		Integer[] arr= {1,2,5,8,10,2,6};
		
		int big=arr[0];
		int big1=arr[0];		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>big) {
				big1=big;
				big=arr[i];
				
			}else if(arr[i]>big1 && arr[i]!=big) {
				big1=arr[i];
			}
		}
		
		System.out.println(big);
		System.out.println(big1);
		
	}

}
