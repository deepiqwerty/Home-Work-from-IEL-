package lesson09_Interface_Anonymuos;

public class Dog implements Animal, Pet  {

	@Override
	public void play() {
		
		System.out.println("The dog plays fetch");
		
	}

	@Override
	public void animalSound() {
		// - Same method name as Pig, but Dog defines its own behavior
		// - Polymorphism: one interface method, different outputs per class
		System.out.println("The dog says: woof woof");
	}

	@Override
	public void sleep() {
		
		System.out.println("Zzz");
		
	}

}
