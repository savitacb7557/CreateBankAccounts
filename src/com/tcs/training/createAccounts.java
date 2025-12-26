package com.tcs.training;

public class createAccounts {

	public static void main(String[] args) {
		
		Account account = new Account();//new keyword will make a call to the class Account 
		
		account.setAccountNumber(1234);
		account.setBalance(15000);
		account.setAccountHolderName("Savita");
		
		System.out.println(account.getBalance());
		System.out.println(account.getAccountNumber());
		System.out.println(account.getAccountHolderName());
		
		Account a2= new Account(5678,14500.65,"Bharamagoudra");
		System.out.println(a2);
		System.out.println(a2.getBalance());
		System.out.println(a2.getAccountNumber());
		System.out.println(a2.getAccountHolderName());		
		
		System.out.println(account.hashCode());
		System.out.println(a2.hashCode());	
		
		//Object comparision
		boolean result = account == a2;
		System.out.println(result);
		
		result = account.hashCode() == a2.hashCode();
		System.out.println(result);		
		
		result = account.equals(a2);
		System.out.println(result);	
		
		
		Account a4 = account;
		a4.setBalance(account.getBalance()+7777);
		System.out.println(a4);

	}


}
