package lesson07_Inheritance_Polymorphism_AbstractionDeepi;

public class Pig  extends Animal{
	
	// Pattern 1 - void: prints directly inside the method (no syso needed in main)
	@Override
	public void animalSound (){
		System.out.println("The pig says: wee wee");
	}
	
	// Pattern 2 - Return-value pattern (String — sends text back to main, so main has to print it):
	/*
	public class Pig extends Animal {
		@Override
		public String animalSound() {
			return "The pig says: wee wee";
	}
}
	 */
	
	// Pattern 3 - super keyword: calls the parent (Animal) method first, then runs Pig's code
		/*
		public class Pig extends Animal {
			@Override
			public void animalSound() {
				super.animalSound(); // Prints "The animal makes a sound" // Call the parent method
				System.out.println("The pig says: wee wee");
			}
		}
		*/
	
	// Pattern 4 - super() constructor: builds the parent (Animal) part FIRST, then Pig
	/*
	public Pig() {
		super(); // Must ALWAYS be the very first line in the constructor!
		System.out.println("Pig is created");
	}
	*/

}
