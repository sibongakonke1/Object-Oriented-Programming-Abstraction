package OOPP6;

/*This class carries main method for:
 * abstract class Vehicle
 * Car
 * Motorcycle
 */


public class VehicleMain{

	public static void main(String[] args) {
		Vehicle vehicle;
		
		vehicle=new Car("Range Rover");
		vehicle.startEngine();
		
		vehicle=new Motorcycle("Hyndai");
		vehicle.startEngine();
	}

}
