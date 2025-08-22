package banking_system;

public class Account {
	private static int next=1;
	private int accNo;
	private String aname;
	private double balance;

	Account(String aname,double balance) {
		this.accNo=next++;
		this.aname=aname;
		this.balance=balance;
	}
	
	Account(String aname){
		this(aname,0.0);
	}

	public int getAccNo() {
		return accNo;
	}


	public String getAname() {
		return aname;
	}

	

	public double getBalance() {
		return balance;
	}

	
	public boolean deposite(double amount) {
		if(amount>0) {
			balance=balance+amount;
			return true;
		}
		return false;
	}
	
	public boolean withdraw(double amount) {
		if(balance>0 && balance>amount) {
			balance=balance-amount;
			return true;
		}
		return false;
	}
	

	public boolean transfer(Account target, double amount) {
		
		if(balance>amount && balance>0) {
			balance=balance-amount;
			target.deposite(amount);
			return true;
		}
		return false;
		
	}
	
	@Override
	public String toString() {
		
		return this.getAccNo()+" "+this.getAname()+" "+this.getBalance();
	}
	
	

}
