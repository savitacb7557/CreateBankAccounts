package com.tcs.training;

public class Account {
	
	//Every object will have "state" and "behavior"
	
	//as below variables are created outside method,inside class then those variables are Global variables
	//if we not set any value and try to print then it will prints default values.
	private int accountNumber;

	private double balance;
	private String accountHolderName;
	

	
	//no argument constructor//default constructor--the constructor will be in default state.
	public Account() {
		this.accountNumber =000;
		this.balance = 00001;
		this.accountHolderName ="Savita";		
	}
	
	//parameterized constructor
	public Account(int accountNumber, double balance, String accountHolderName) {
		
		//by using this keyword we can tell to compiler that to consider object created for this parameterised constructor
		//to consider current object created from this constructor
		this.accountNumber =accountNumber;
		this.balance = balance;
		this.accountHolderName = accountHolderName;
	}

	public int getAccountNumber() {
		return this.accountNumber;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	public double getBalance() {
		return this.balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getAccountHolderName() {
		return this.accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	
	
	@Override
	public String toString() {
		return "Account [accountNumber=" + accountNumber + ", balance=" + balance + ", accountHolderName="
				+ accountHolderName + "]";
	}

}