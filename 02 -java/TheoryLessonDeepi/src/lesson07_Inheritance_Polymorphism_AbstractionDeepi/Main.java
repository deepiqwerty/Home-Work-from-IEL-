package lesson07_Inheritance_Polymorphism_AbstractionDeepi;

public class Main {
	
	public static void main(String[] args) {
		// Polymorphism: parent type (Animal) on the left, child object (Pig / Dog) on the right
		Animal myAnimal = new Animal();
		Animal myPig = new Pig();
		Animal myDog = new Dog();
		
		// Note: I did not need System.out.println (syso) in main because System.out.println
		// is already inside the animalSound() method of Animal, Pig, and Dog,
		// and the method's return type is void.
		
		
		// Pattern 1 (void): method prints directly, so no syso is needed here
		myAnimal.animalSound();
		myPig.animalSound();
		myDog.animalSound();
		
		// Pattern 2 (String): if animalSound() returns a String instead of void, main must print it:
		// System.out.println(myAnimal.animalSound());
		// System.out.println(myPig.animalSound());
		// System.out.println(myDog.animalSound()); 
		// BEST PRACTICE

		// Pattern 3 (super): Without super, Pig replaces Animal's sound.
		// With super.animalSound(), Java runs Animal's sound first, and then Pig's sound (prints 2 lines).
		
		// Pattern 4 (super() constructor): When you do `new Dog()`, Java runs Animal's constructor FIRST,
		// and then Dog's constructor (prints "Animal is created", then "Dog is created").
		// Rule: super() MUST be the very first line inside the child constructor.
		
		
		
		
		
		
		
		
	}

	
}