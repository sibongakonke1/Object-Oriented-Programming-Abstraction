package OOPP6;

/*Abstract class Animal1 for:
* Dog
*Lion
*Elephant
*/

abstract class Animal1 {
	String name;
	
	public Animal1(String name) {
		this.name=name;
	}
	
	abstract void makeSound();
	abstract void eat();
	

}
