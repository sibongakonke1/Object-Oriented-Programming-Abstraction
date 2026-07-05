package OOPP6;

//This class carries main method for abstract class CurrentAccount, Child classes, current account and SavingsAccount
public class BankAccountMain {

	public static void main (String[] args) {
		
		BankAccount account;
		
		account=new SavingsAccount(500);
		account.withdraw(200);
		
		account=new CurrentAccount(500);
		account.withdraw(300);
		
	}
}
