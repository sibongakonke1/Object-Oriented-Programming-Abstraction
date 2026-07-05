package OOPP6;

public class CreditCardPayment extends Payment {
	
	@Override
	public void pay(double amount){
		System.out.println("Paid R "+amount + " with a card");
	}
	
}
