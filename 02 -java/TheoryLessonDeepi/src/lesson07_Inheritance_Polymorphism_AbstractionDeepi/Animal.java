package lesson07_Inheritance_Polymorphism_AbstractionDeepi;

public class Animal {
	
	// Pattern 1 - void: prints directly inside the method (no syso needed in main)
	
	public void animalSound() {
		System.out.println(" The animal makes a sound");
	}
	
	
	// Pattern 2 - Return-value pattern (String — sends text back to main, so main has to print it):
	/*
	 * public class Animal {
		public String animalSound() {
			return "The animal makes a sound";
		}
	}
	 */
	
	// Pattern 4 - Parent Constructor (runs first when a child object is created):
		/*
		public Animal() {
			System.out.println("Animal is created");
		}
		*/
}
