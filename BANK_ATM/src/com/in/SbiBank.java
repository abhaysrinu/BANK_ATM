package com.in;

import java.util.LinkedHashMap;
import java.util.Scanner;
class ATM{
	private double depositAmount;
	private double withdrawAmount;
	private double balanceAmount;
public ATM(double depositAmount, double withdrawAmount, double balanceAmount) {
	super();
	this.depositAmount = depositAmount;
	this.withdrawAmount = withdrawAmount;
	this.balanceAmount = balanceAmount;
}

// creating default constructor
public ATM(){
	super();
}

//getter and setter methods
public double getDepositAmount() {
	return depositAmount;
}
public void setDepositAmount(double depositAmount) {
	this.depositAmount = depositAmount;
}
public double getWithdrawAmuont() {
	return withdrawAmount;
}
public void setWithdrawAmuont(double withdrawAmuont) {
	this.withdrawAmount = withdrawAmuont;
}
public double getBalanceAmount() {
	return balanceAmount;
}
public void setBalanceAmount(double balanceAmount) {
	this.balanceAmount = balanceAmount;
}
}

// creating an interface
interface AtmOperationInteref{
	void depositAmount(double depositAmount)throws Exception;
	void withdrawAmount(double withdrawAmount)throws Exception;
	void viewBalance()throws Exception;
	void viewMiniStatement()throws Exception;
	void viewExit()throws Exception;
}

//implementing interface
class AtmOperationInterefImpl implements AtmOperationInteref{
	ATM atm = new ATM();
	
// LinkedHashMap preserves insertion order for Ministatement
	LinkedHashMap<Double,String> lhm = new LinkedHashMap<Double,String>();
	
	//deposit amount
	public void depositAmount(double depositAmount) throws Exception {
		if(depositAmount % 100 == 0) {
			Thread.sleep(3000);
			lhm.put(depositAmount, ": Deposited");
			System.out.println("Rs." + depositAmount + "/- has been deposited successfully..");
			Thread.sleep(2000);
			atm.setBalanceAmount(atm.getBalanceAmount() + depositAmount);
			viewBalance();
		}
		else {
			System.out.println("Please enter amount in multiples of 100's.. ");
		}
	}
	
	//withdraw amount
	public void withdrawAmount(double withdrawAmount) throws Exception {
		if(withdrawAmount % 100 == 0) {
			if(withdrawAmount <= atm.getBalanceAmount()) {
				Thread.sleep(3000);
				lhm.put(withdrawAmount, " : withdraw");
				System.out.println("Collect your cash Rs." + withdrawAmount + "/-");
				Thread.sleep(2000);
				atm.setBalanceAmount(atm.getBalanceAmount() - withdrawAmount);
				viewBalance();
			}
			else {
				System.out.println("Insufficient Balance..");
			}
		}
		else {
			System.out.println("Please enter amount in multiples of 100's.. ");
		}
	}
	
	//view balance
	public void viewBalance() {
		System.out.println("available balance Rs." + atm.getBalanceAmount() +"/-");
	}
	
	//mini statement
	public void viewMiniStatement() {
		lhm.forEach((i,j) -> System.out.println(i + " " +j));
		System.out.println("available balance Rs." + atm.getBalanceAmount() +"/-");
	}
	
	//exit
	public void viewExit() {
		System.out.println("Collect your ATM card !!");
		System.out.println("Thanks for using SBI ATM !!");
		System.exit(0);
	}
	}


public class SbiBank {
	public static void main(String[] args) throws Exception {
		int accountNumber = 1234;
		int password = 123;
		AtmOperationInterefImpl a = new AtmOperationInterefImpl();
		Scanner scan = new Scanner(System.in);
		System.out.println("Hello, Welcome to SBI ATM!!");
		
		// accepting and validating account details
		System.out.println("Enter your account number : ");
		int an = scan.nextInt();
		if(an == accountNumber) {
			System.out.println("Enter your password : ");
			int pwd = scan.nextInt();
			if(pwd == password){
				while(true) {
					System.out.println();
					Thread.sleep(3000);
				System.out.println("1.deposit \n2.withdraw \n3.balance amount \n4.mini statement \n5.exit");
				System.out.println("Enter your choice : ");
				int choice = scan.nextInt();
				if(choice == 1) {
					System.out.println("Enter amount to be deposited : ");
					int depositAmount = scan.nextInt();
					if(depositAmount > 0) {
						a.depositAmount(depositAmount);
						}
					else {
						System.out.println("Invalid amount..");
					}
					}
				else if(choice == 2) {
					System.out.println("Enter amount to be withdraw : ");
					int withdrawAmount = scan.nextInt();
					if(withdrawAmount > 0) {
						a.withdrawAmount(withdrawAmount);
					}
					else {
						System.out.println("Invalid amount..");
					}
				}
				else if(choice == 3) {
					a.viewBalance();
				}
				else if(choice == 4) {
					a.viewMiniStatement();
				}
				else if(choice == 5) {
					a.viewExit();
				}
				else {
					System.out.println("Invalid choice, please enter valid choice.. ");
					//System.exit(0);
				}
				}
			}
			else {
				System.out.println("Invalid password");	
			}
		}
		else {
			System.out.println("Invalid account number");
		}
		scan.close();
	}

}
