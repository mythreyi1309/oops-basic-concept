package banking_system;

public class MainImplementation {

	public static void main(String[] args) {
		Bank b=new Bank();
		b.creatAccount("Alice");
		b.creatAccount("Anag",3000.0);
		b.creatAccount("Nick", 10000.0);
		
		b.deposit(2, 2000.0);
		b.withdraw(3, 1000);
		b.transfer(3,1, 2000.0);
		b.displayAccounts();
	}

}
