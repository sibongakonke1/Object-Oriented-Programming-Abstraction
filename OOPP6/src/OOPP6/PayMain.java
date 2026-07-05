package OOPP6;

//This class carries the main method for Payment, CreditCardPayment, CreditCardPayment

public class PayMain{
	
	public static void main(String[] args){
		Payment payment;
		
	payment= new CashPayment();
	payment.pay(500.0);
	
	payment=new  CreditCardPayment();
	payment.pay(500.0);
			
	}
	
}
