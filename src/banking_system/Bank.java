package banking_system;

public class Bank {

	private Account[] accounts=new Account[10];
	private int acount=0;
	
	public void creatAccount(String aname) {
		if(acount<accounts.length) {
			accounts[acount++]=new Account(aname);
			System.out.println("Account created successfully ");
		}else {
			System.out.println("No Space remaining !! Fully filled");
		}
	}
	public void creatAccount(String aname , double amount) {
		if(acount<accounts.length) {
			accounts[acount++]=new Account(aname,amount);
			System.out.println("Account created successfully ");
		}else {
			System.out.println("No Space remaining !! Fully filled");
		}
	}
	
	public Account findAccount(int accNo) {
		for(int i=0;i<accounts.length;i++) {
			if(accounts[i].getAccNo()==accNo) { 
				return accounts[i];
			}
		}
		return null;
	}
	public void deposit(int accountNo,double amount) {
		Account a1=findAccount(accountNo);
		if(a1!=null) {
			if(a1.deposite(amount)) {
				System.out.println("Amount deposited successfully");
			}else {
				System.out.println("Amount not deposited due user error");
			}
			
		}else {
			System.out.println("No account found ");
		}
	}
	public void withdraw(int accountNo,double amount) {
		Account a1=findAccount(accountNo);
		if(a1!=null) {
			if(a1.withdraw(amount)) {
				System.out.println("Successfull withdrawal of the amount ");
			}else {
				System.out.println("Amount not withdrawn due user error");
			}
			
		}else {
			System.out.println("No account found ");
		}
	}
	
	public void transfer(int fromAcc , int toAcc , double amount) {
		Account fromAccount=findAccount(fromAcc);
		Account toAccount=findAccount(toAcc);
		if(fromAccount==null && toAccount==null) {
			System.out.println("Transaction failed !! ");
		}else {
			fromAccount.transfer(toAccount, amount);
		}
		
	}
	
	public void displayAccounts() {
		for(int i=0;i<acount;i++) {
			System.out.println(accounts[i]);
		}
	}

}
