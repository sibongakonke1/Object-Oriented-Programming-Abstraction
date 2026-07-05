package OOPP6;

//subclass for Employee

public class Teacher extends Employee{
	
	public Teacher(String name) {
		super(name);
	}
	
	@Override
	public void work() {
		System.out.println(name+ " works as a Teacher ");
	}	

}
