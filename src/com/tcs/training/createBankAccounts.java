package com.tcs.training;

public class createBankAccounts {

	public static void main(String[] args) throws IllegalArgumentException{
		Bank bank = new Bank();
		 
		Account a1 = new Account(201,3000,"John");
		bank.addAccount(a1);
		
		Account a2=new Account(202,5000,"Geon");
		bank.addAccount(a2);
		
		Account a3=new Account(203,7000,"Jiyan");
		bank.addAccount(a3);
		
		Account a4=new Account(204,5000,"MGeon");
		bank.addAccount(a4);
		
		Account a5=new Account(205,9000,"MJiyan");
		bank.addAccount(a5);
		
		/*Account a6=new Account(206,7000,"MJiyan");
		bank.addAccount(a6);---as we have considered array length as 5, it will only take values from 0-4 here it is 1-5, if we add this 6th element then operation will not be performed.*/
		
		System.out.println(a3.getBalance());
		
		double depositAmount = bank.deposit(205, 20000);
		System.out.println("New balance after deposit : "+depositAmount);//total deposit amount of accHolder 205 
		
		double withdrawAmount = bank.withdraw(205, 5000);//deducts this 5000 from the total deposit amount of the 205account Holder
		System.out.println("New balance after withdraw : "+withdrawAmount); 

		ATM atm = new ATM(bank,701,"whitefield",true,500,200,100);
		//1st dispense method of ATM class
		atm.dispense(203,10000,10,10,30);
		
		//2nd dispense method of ATM class
		atm.dispense(205,15000);

		
		//3rd dispense method of ATM class
		atm.dispense(204,10,10,30);

		throw new IllegalArgumentException();

	}

}
