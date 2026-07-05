package OOPP6;

/*This class carries main method for abstract class Animal1 
 * children classes:
 * Dog1
 * Lion1
 * Elephant
 */

public class Animal1Main {

	public static void main(String[] args) {
		
		Animal1 animal;
		
		animal=new Dog1("dog");
		animal.makeSound();
		animal.eat();
		
		animal=new Lion1("lion");
		animal.makeSound();
		animal.eat();
				
		animal=new Elephant("elephant");
		animal.makeSound();
		animal.eat();
		
	}

}
