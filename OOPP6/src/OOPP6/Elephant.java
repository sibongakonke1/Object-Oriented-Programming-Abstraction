package OOPP6;


//Child class for Animal1

public class Elephant extends Animal1{
	
	public Elephant(String name) {
		super(name);		
	}

	@Override
	public void makeSound() {
		System.out.println(name+": Trumpet!");
	}
	
	public void eat() {
		System.out.println(name+ " eats grass");
		System.out.println();
	}	
	
}
