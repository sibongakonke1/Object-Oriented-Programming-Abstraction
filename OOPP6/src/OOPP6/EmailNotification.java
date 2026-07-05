package OOPP6;

//This is a subclass for Notification

public class EmailNotification extends Notification {

	@Override
	public void sendMessage(String message) {
	System.out.println("Hello, this is your email notification");	
	}
	
}
