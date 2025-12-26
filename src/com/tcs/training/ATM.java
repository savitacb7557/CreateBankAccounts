package com.tcs.training;

public class ATM {
	
	private int atmId;
	private String location;
	private boolean status;
	
	private int currency500;
	private int currency200;
	private int currency100;
	private Bank bank;

	
	public ATM(Bank bank,int atmId,String location,boolean status,int currency500,int currency200,int currency100) {
		this.bank = bank;
		this.atmId = atmId;
		this.location=location;
		this.status=status;
		this.currency500 = currency500;
		this.currency200 = currency200;
		this.currency100 = currency100;

	}
	
	//1st dispense method 
	public void dispense(int accountNo,int amount, int cashIn500, int cashIn200, int cashIn100) {
		Account accounts[] = bank.getAccounts();
		for(Account account:accounts) {
			if(account.getAccountNumber() == accountNo) {
				if(account.getBalance() >= amount) {
					int totalAmount = ((500*cashIn500)+(200*cashIn200)+(100*cashIn100));
				if(totalAmount == amount){
					if(this.currency500 >= cashIn500 && this.currency200 >= cashIn200 && this.currency100 >= cashIn100) {
						System.out.println("account balance was:"+account.getBalance());						
						account.setBalance(account.getBalance()-amount);
						System.out.println("After transaction cash in amount:"+account.getBalance());
						this.currency500 -= cashIn500;
						this.currency200 -= cashIn200;
						this.currency100 -= cashIn100;
						System.out.println("Please collect cash");
						break;
					}
				}else {
					System.out.println("invalid denomination, Please check");
				}
			} 
			}
		}
	}
	
	//2nd dispense method 
	public void dispense(int accountNo,int amount) {
		Account accounts[] = bank.getAccounts();
		for(Account account:accounts) {
			if(account.getAccountNumber() == accountNo) {
				if(account.getBalance() >= amount) {
					if(amount == (500*2)+(200*15)+(100*10)) {
						if(this.currency500 >= 500 && this.currency200 >= 200 && this.currency100 >= 100) {
							account.setBalance(account.getBalance()-amount);
							this.currency500 -= 2;
							this.currency200 -= 15;
							this.currency100 -= 10;
							System.out.println("Please collect cash");
							break;
						}
					}
				  } 
				}
			}
		}
	
	
	//3rd dispense method
	public void dispense(int accountNo,int cashIn500, int cashIn200, int cashIn100) {
		Account accounts[] = bank.getAccounts();
		for(Account account:accounts) {
			if(account.getAccountNumber() == accountNo) {
				int amount =((500*cashIn500)+(200*cashIn200)+(100*cashIn100)) ;
				if(this.currency500 >= cashIn500 && this.currency200 >= cashIn200 && this.currency100 >= cashIn100) {
					account.setBalance(account.getBalance()-amount);
					System.out.println("After transaction cash in amount:"+account.getBalance());
					this.currency500 -= cashIn500;
					this.currency200 -= cashIn200;
					this.currency100 -= cashIn100;
					System.out.println("Please collect cash");
					break;
					
				}
			}
			
		}
		
	}
}
