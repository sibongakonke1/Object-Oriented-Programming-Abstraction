package OOPP6;

/*This class carries a main method for:
 *  Abstract class Notification,
 * EmailNotification
 * SMSNotification
 */

public class NotificationMain {

	public static void main(String[] args) {
		Notification notification;
		
		notification=new EmailNotification();
		notification.sendMessage("Email");
		
		
		notification=new SMSNotification();
		notification.sendMessage("SMS");
		
	}

}
