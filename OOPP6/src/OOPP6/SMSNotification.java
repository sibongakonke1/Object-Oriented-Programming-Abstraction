package OOPP6;

//This is a subclass for Notification

class SMSNotification extends Notification{
	
	@Override
	public void sendMessage(String message) {
	System.out.println("Hello, this is your SMS notification");	
	}

}
