package model.account;

import model.customer.Customer;

public class Account implements  Transferable {

	private int accountNumber;
	private Customer coustomer;
	private double balance;
	public Account(int accountNumber, Customer coustomer, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.coustomer = coustomer;
		this.balance = balance;
	}
	public int getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	public Customer getCoustomer() {
		return coustomer;
	}
	public void setCoustomer(Customer coustomer) {
		this.coustomer = coustomer;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	//Deposit method
	
	public void deposit(double amount) {
		 if(amount > 0) {
			 balance += amount;
			 
			 System.out.println("RS"+amount +"Deposit Successfully");
			 System.out.println("Current Balance: RS "+balance);
		 }else {
			 System.out.println("Invalid Deposite Amount");
		 }
	}
	
	//withdrawal Method 
	public void withdraw(double amount) {
		if(amount <= balance ) {
			balance -= amount;
			
			System.out.println("RS "+amount+" withdrawn Successfully");
			System.out.println("Remaing Balance :"+ balance);
		}else {
			System.out.println("Insfficient Balance! Avalabe Balance: RS "+balance);
		}
	}
	//Money Transfer
	@Override
	public void transfer(Account reciver, double amount) thows InsufficientBalanceException{
		try {
		this.withdraw(amount);
		reciver.deposit(amount);
		
		System.out.println("\nTransfer Successful");
		System.out.println("From A/C:"+ this.accountNumber);
		System.out.println("A/C"+ reciver.accountNumber);
		
		}catch(InsufficientBalanceException) {
			System.out.println("e.getMessage");
			
			
		}
		
	}
	
}
