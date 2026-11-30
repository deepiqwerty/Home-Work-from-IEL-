package lesson07_Inheritance_Polymorphism_AbstractionDeepi;

public class Dog extends Animal {

	// Pattern 1 - void: prints directly inside the method (no syso needed in main)
	@Override
	public void animalSound() {
		System.out.println("The dog says: bow wow");
	}
	
	// Pattern 2 - Return-value pattern (String — sends text back to main, so main has to print it):
	/*
	public class Dog extends Animal {
		@Override
		public String animalSound() {
			return "The dog says: bow wow";
		}
	}
	*/
	
	// Pattern 3 - super keyword: calls the parent (Animal) method first, then runs Dog's code
	/*
	public class Dog extends Animal {
		@Override
		public void animalSound() {
			super.animalSound(); // Prints "The animal makes a sound"
			System.out.println("The dog says: bow wow");
		}
	}
	*/
	
	// Pattern 4 - super() constructor: builds the parent (Animal) part FIRST, then Dog
	/*
	public Dog() {
		super(); // Must ALWAYS be the very first line in the constructor!
		System.out.println("Dog is created");
	}
	*/
}
