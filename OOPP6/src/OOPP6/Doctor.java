package OOPP6;

//Subclass for Person

public class Doctor extends Person {
	
	public Doctor(String name, int age) {
		super(name,age);	
	}

	@Override
	
	public void introduce() {
			System.out.println("Hi my name is "+ name+ " I am a Doctor. "+" I am " + age+ " years old");
		}		
}
