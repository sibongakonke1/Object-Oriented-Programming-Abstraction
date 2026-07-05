package OOPP6;

//Child class for Animal1

public class Lion1 extends Animal1{
	
	public Lion1(String name) {
		super(name);
	}
	
	@Override
	public void makeSound() {
		System.out.println(name+": Roar");
	}
	
	public void eat() {
		System.out.println(name+ " eats meat");
		System.out.println();
	}

}
