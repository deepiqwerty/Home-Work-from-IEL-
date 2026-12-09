package lesson09_Interface_Anonymuos;

public class Pig implements Animal {

	//Pig "implements" the Animal interface
	
	@Override
	public void animalSound() {
		// The body of animalSound() is provided here	
		System.out.println(" The pig says: wee wee");
	}

	@Override
	public void sleep() {
		// The body of sleep() is provided here
		System.out.println("Zzz");
	}

	
	

}
