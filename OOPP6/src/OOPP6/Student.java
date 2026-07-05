package OOPP6;

//Subclass for Person

public class Student extends Person{
	
	public Student(String name, int age){
	super(name,age);				
	}
	
	@Override
	
public void introduce() {
		System.out.println("Hi my name is "+ name+ " I am a student." +" I am " + age+ " years old");
	}
	
}
