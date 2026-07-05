package OOPP6;

//carries main methods foe abstract class Emloyee and its subclasses, Developer, Teacher

public class EmploteeMain {

	public static void main(String[] args) {
		
		Employee employee;
		
		employee=new Developer("Konke ");
		employee.work();
		
		employee=new Teacher("Angel");
		employee.work();			
			
	}
}
