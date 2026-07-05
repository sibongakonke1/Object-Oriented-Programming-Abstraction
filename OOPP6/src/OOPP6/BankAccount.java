package OOPP6;

//abstract class for SavingsAccount, CurrentAccount

abstract class BankAccount {
	double balance;
	
	public BankAccount(double balance) {
		this.balance=balance;
	}
	
	abstract void withdraw(double amount);	
}
