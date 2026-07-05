package OOPP6;

//Child class for Vehicle

public class Motorcycle extends Vehicle {
	
	public Motorcycle(String brand) {
		super(brand);		
	}
	
	public  void startEngine() {
		System.out.println(" I am Strating the engine of my "+brand +" motor cycle");
	}

}
