package OOPP6;

/*This class carries the main method for Abstract class Appliance, subclasses, 
Television
Refrigerator
WashingMachine 
*/


public class ApplianceMain {
	
	public static void main(String[] args) {
	Appliance appliance;
	
	appliance=new Television();
	appliance.turnOn();
	
	appliance=new Refrigerator();
	appliance.turnOn();
	
	appliance=new WashingMachine();
	appliance.turnOn();
	
	}
}
