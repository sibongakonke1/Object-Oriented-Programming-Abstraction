package OOPP6;

//Carries main methoths for Abstact class Animal with subclasses Dog,Cat

public class AnimalMain {

	public static void main (String[] args){	
		Animal animal;
		
		animal=new Dog();
		animal.makeSound();
		
		animal=new Cat();
		animal.makeSound();
				
	}
		
}
