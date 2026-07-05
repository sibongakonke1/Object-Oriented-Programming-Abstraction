package OOPP6;

//subclass for bank account

public class CurrentAccount extends BankAccount{

	
	public CurrentAccount(double balance){
		super(balance);
	}
	
	
	@Override
	public void withdraw(double amount) {
		  System.out.println("You have successfully withdrwan "+amount+ " from your current account");
	  }
}
