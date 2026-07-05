package OOPP6;

/*Abstract class for:
 * Student
 *Doctor
 *Educator 
 */


abstract class Person {
	String name;
	int age;
	
	abstract void introduce();
	
	
	public Person(String name, int age){
		this.name=name;
		this.age=age;
	}

}
