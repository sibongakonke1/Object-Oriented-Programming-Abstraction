package OOPP6;

/*This class carries a main method for:
 * Abstract class Person
 * Children classes:
 * Student
 * Doctor
 * Educator
 */

public class PersonMain{

	public static void main(String[] args) {
	
		Person person;
		
		person= new Student("Konke",27);
		person.introduce();
		
		person= new Doctor("Agel",30);
		person.introduce();
		
		
		person= new Educator("Mark",32);
		person.introduce();
		
	}

}
