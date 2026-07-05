package OOPP6;

//subclass for Employee

class Developer extends Employee{
	
	public Developer(String name){
		super(name);
	}
	
	@Override
	public void work() {
		System.out.println(name+" works as a developer ");
	}
}
