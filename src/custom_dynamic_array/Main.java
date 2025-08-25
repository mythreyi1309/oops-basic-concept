package custom_dynamic_array;

public class Main {

	public static void main(String[] args) {
		CustomArrayList myList=new CustomArrayList();
		myList.addElement(10);
		myList.addElement(33);
		myList.addElement(89);
		myList.addElement(100);
		myList.display();
		System.out.println(myList.get(2));
		System.out.println(myList.size());
		
	}

}
