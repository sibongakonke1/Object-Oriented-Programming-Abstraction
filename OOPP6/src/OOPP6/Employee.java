package OOPP6;

//Super class for Children and Teacher

abstract class Employee {
	String name;
	
	public Employee(String name) {
		this.name=name;		
	}
	
	public abstract void work();
	
}
