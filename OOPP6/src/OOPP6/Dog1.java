package OOPP6;

//Child class for Animal1

public class Dog1 extends Animal1 {
	
	public Dog1(String name) {
		super(name);
	}
	
	@Override
	public void makeSound() {
		System.out.println(name+": Woof woof!");
	}
	
	public void eat() {
		System.out.println(name+ " eats meat and dog food");
		System.out.println();
	}

}
