package lesson09_Interface_Anonymuos;

public class Main3 {
	
	// Anonymous class stored in variable "myCat" implementing existing Animal interface
	
	public static void main(String[] args) {
		// - Anonymous class implementing the Animal interface on the fly
				Animal myCat = new Animal() {
					@Override
					public void animalSound() {
						System.out.println("The cat says: meow meow");
					}

					@Override
					public void sleep() {
						System.out.println("Purr... Zzz");
					}
				}; // semicolon required to end the object creation statement

				myCat.animalSound();
				myCat.sleep();
	}

}
