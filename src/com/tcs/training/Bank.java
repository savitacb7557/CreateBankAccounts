package com.tcs.training;
public class Bank {
	
	private Account accounts[] = new Account[5];
	int index =-1;
	
	public Bank(){
		
	}
	
	public Bank(Account[] accounts){
		super();
		this.accounts = accounts;
	}

	public Account[] getAccounts() {
		return accounts;
	}
	
	/*public void setAccount(Account acc) {
			this.accounts = accounts;
		}*/

	public void addAccount(Account acc) {
		if(index <accounts.length-1) {
			this.accounts[++index] = acc;
		}
		else {
		System.out.println("operation cannot be performed");
	}
	}
	
	public double deposit(int accountNumber, double amount) {
		double newBal=0.0;
		//boolean flag=false;
		if(amount>0.0) {
		for(Account act:accounts) {
			if(act != null && act.getAccountNumber() == accountNumber) {
				act.setBalance(act.getBalance() + amount);
				newBal = act.getBalance();
				System.out.println("new balance is:"+newBal);
				break;
			}
		}
		System.out.println("after deposit money : "+newBal);
	}else {
		System.out.println("amount should not be negative");
	}
		return newBal;
	}
		
		public double withdraw(int accountNumber, double amount) {
			double balanceWithdraw=0.0;
			//boolean flag=false;
			for(Account act:accounts) {
				if(act != null && act.getAccountNumber() == accountNumber) {
					if(act.getBalance() >= amount) {
					act.setBalance(act.getBalance() - amount);
					balanceWithdraw=act.getBalance();
					break;
		}
					else {
						act.setBalance(act.getBalance());
						System.out.println("cannot withdraw money as your balance is:"+act.getBalance());
					}
	            }
			}
			return balanceWithdraw;
			
	}
}
