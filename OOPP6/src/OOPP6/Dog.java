package OOPP6;

//Subclass for animal

class Dog extends Animal{
	
	public void makeSound() {
		System.out.println("Dog: Woof woof!");
	}
	
	public static void main (String[] args){	
		Dog dog=new Dog();
		dog.makeSound();
		
		Cat cat=new Cat();
		cat.makeSound();		
		
	}

}
