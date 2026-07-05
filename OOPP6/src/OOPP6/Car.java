package OOPP6;

//Child class for Vehicle

public class Car extends Vehicle {
	
	public Car(String brand) {
		super(brand);
	}
	
	public  void startEngine() {
		System.out.println(" I am Strating the engine of my "+brand+ " car ");
	}

}
