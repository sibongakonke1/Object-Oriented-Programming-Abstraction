package OOPP6;

/*Abstract class for:
 * Car
 * Motorcycle
 */

abstract class Vehicle{
	String brand;
	
	public Vehicle(String  brand) {
		this.brand=brand;
	}
	
	abstract void startEngine();
	
}
