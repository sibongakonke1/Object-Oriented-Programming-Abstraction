package OOPP6;

//Subclass for Person

public class Educator extends Person  {
	
	public Educator(String name, int age) {
		super(name,age);
	}

	@Override
	public void introduce() {
			System.out.println("Hi my name is "+ name+ " I am an educator. " +" I am "+ age+ " years old");
		}
}
