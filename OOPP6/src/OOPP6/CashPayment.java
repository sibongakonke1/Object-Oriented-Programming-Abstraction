package OOPP6;

//Subclass Payment

public class CashPayment extends Payment{
	
	@Override
	public void pay(double amount) {
		System.out.println("Paid R "+amount+ " in cash");	
	}
	
}
