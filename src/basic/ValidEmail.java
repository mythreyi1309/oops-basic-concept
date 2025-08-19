package basic;

public class ValidEmail {

	public static boolean isValidEmail(String email) {
		if(!email.contains("@") || !email.contains(".")) {
			return false;
		}
		int at=email.indexOf("@");
		int dot=email.lastIndexOf(".");
		if(at>dot) {
			return false;
		}
		if(at==0 || at==email.length()-1) {
			return false;
		}
		if(dot==email.length()-1) {
			return false;
		}
		return true;
	}
	
	public static void main(String[] args) {
		System.out.println(isValidEmail("test@example.com"));
		System.out.println(isValidEmail("j.gmail@com"));
		System.out.println(isValidEmail("wow@gmailcom"));
	}

}
