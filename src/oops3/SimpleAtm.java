package oops3;

import java.util.Scanner;

public class SimpleAtm {

	public static void main(String[] args) {
		int[] pins= {101,102,103,104,105};
		double[] balances= {10000.0,7000.0,3000.0,5000.0,20000.0};
		int userIndex=-1;
		Scanner scan=new Scanner(System.in);
		for(int j=1;j<4;j++) {
			
			System.out.println("Enter the pin:");
			int n=scan.nextInt();
			for(int i=0;i<pins.length;i++) {
				if(pins[i]==n) {
					userIndex=i;
					break;
				}
			}if(userIndex!=-1) {
				break;
			}
			if(userIndex==-1) {
				System.out.println("Invalid pin..");
		}
		}
		
		if(userIndex==-1) {
			System.out.println("Exiting...");
			return;

		}else {
			System.out.println("Welcome..... \n Your current balance is "+balances[userIndex]);
			System.out.println("Choose the options amoungh below : \n 1) Desposit \n 2)Withdraw \n 3)Current Balance\n");
			int option=scan.nextInt();
			if(option==1) {
				System.out.println("How much amount you want to deposit :");
				double amount=scan.nextDouble();
				if(amount!=0){
					balances[userIndex]=balances[userIndex]+amount;
					System.out.println("Amount Deposited successfully and the current balance is "+balances[userIndex]);
				}else {
					System.out.println("Unsuccessfull !! , enter proper amount to deposit ");
				}
				
			}else if(option==2) {
				System.out.println("How much amount you want to withdraw :");
				double amount=scan.nextDouble();
				if(balances[userIndex]>=amount){
					balances[userIndex]=balances[userIndex]-amount;
					System.out.println("Amount withdrawn successfully and the current balance is "+balances[userIndex]);
				}else {
					System.out.println("Unsuccessfull !! , insufficient balance ");
				}
				
				
			}else if(option==3) {
				System.out.println("Your balance is "+balances[userIndex]);
			}else {
				System.out.println("Invalid option!!");
			}
		}scan.close();
	}

	}

