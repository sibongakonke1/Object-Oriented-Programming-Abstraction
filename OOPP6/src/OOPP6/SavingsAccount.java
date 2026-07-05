package OOPP6;

//subclass for BankAccount

  class SavingsAccount extends BankAccount{
	  
	  public SavingsAccount(double balance){
		  super(balance);
	  }
	  
	  @Override
	  public void withdraw(double amount) {
		  System.out.println("You have successfully withdrwan "+amount+ "from your savings account");
	  }
	  
}
