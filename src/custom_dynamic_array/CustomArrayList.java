package custom_dynamic_array;

public class CustomArrayList {
	
	private int[] datas;
	private int count;

	public CustomArrayList() {
		this.datas=new int[2];
		count=0;
	}
	
	public void addElement(int element) {
		if(count<datas.length) {
			datas[count]=element;
			count++;
			System.out.println(element+" added into the arraylist ");
		}else {
			resize(element);
		}
	}

	private void resize(int element) {
		int[] newDatas=new int[count*2];
		for(int i=0;i<datas.length;i++) {
			newDatas[i]=datas[i];
		}
		newDatas[count]=element;
		count++;
		datas=newDatas;
		System.out.println(element+" added into the arraylist ");
		
	}
	
	public int get(int index) {
		for(int i=0;i<datas.length;i++) {
			if(i==index) {
				return datas[i];
			}
		}
		return -1;
	}

	public int size() {
		return count;
	}
	
	public void display() {
		for(int i=0;i<count;i++) {
			System.out.print(datas[i]+" ");
		}
		System.out.println();
	}
}
